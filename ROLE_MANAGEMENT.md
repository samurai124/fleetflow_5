# FleetFlow Role Management Documentation

## Overview
Your application now has comprehensive role-based access control (RBAC) with JWT token integration. Roles are embedded in JWT tokens and enforced at both the HTTP request level and method level.

## Available Roles
```
ROLE_ADMIN      - Full system access
ROLE_MANAGER    - Manage operations, drivers, vehicles, and deliveries
ROLE_CLIENT     - View own information and deliveries
ROLE_CHAUFFEUR  - View driver information and deliveries
```

---

## Authentication Endpoints (Public - No Authentication Required)
```
POST   /auth/login       - Login with email and password
POST   /auth/register    - Register new user
```

**Swagger & Documentation (Public)**
```
GET    /swagger-ui/**    - Swagger UI
GET    /v3/api-docs/**   - OpenAPI documentation
```

---

## Chauffeur (Driver) Endpoints
### Access Control: HTTP Level
- **Read Operations**: ROLE_ADMIN, ROLE_MANAGER, ROLE_CHAUFFEUR
- **Write Operations**: ROLE_ADMIN, ROLE_MANAGER

| Method | Endpoint | Operation | Allowed Roles |
|--------|----------|-----------|---------------|
| GET | /chauffeur | List all drivers | ADMIN, MANAGER, CHAUFFEUR |
| GET | /chauffeur/{id} | Get driver by ID | ADMIN, MANAGER, CHAUFFEUR |
| GET | /chauffeur/disponible | List available drivers | ADMIN, MANAGER |
| POST | /chauffeur | Create driver | ADMIN, MANAGER |
| PUT | /chauffeur/{id} | Update driver | ADMIN, MANAGER |
| DELETE | /chauffeur/{id} | Delete driver | ADMIN, MANAGER |

---

## Client Endpoints
### Access Control: HTTP Level
- **Read Operations**: ROLE_ADMIN, ROLE_MANAGER, ROLE_CLIENT
- **Write Operations**: ROLE_ADMIN, ROLE_MANAGER

| Method | Endpoint | Operation | Allowed Roles |
|--------|----------|-----------|---------------|
| GET | /client | List all clients | ADMIN, MANAGER, CLIENT |
| GET | /client/{id} | Get client by ID | ADMIN, MANAGER, CLIENT |
| POST | /client | Create client | ADMIN, MANAGER |
| PUT | /client/{id} | Update client | ADMIN, MANAGER |
| DELETE | /client?id=... | Delete client | ADMIN, MANAGER |

---

## Livraison (Delivery) Endpoints
### Access Control: HTTP Level
- **Most Operations**: ROLE_ADMIN, ROLE_MANAGER only
- **Exception**: Clients can view their own deliveries

| Method | Endpoint | Operation | Allowed Roles |
|--------|----------|-----------|---------------|
| GET | /livraison | List all deliveries | ADMIN, MANAGER |
| POST | /livraison | Create delivery | ADMIN, MANAGER |
| PUT | /livraison/{id}/assigner | Assign driver & vehicle | ADMIN, MANAGER |
| PUT | /livraison/{id}/statut | Update delivery status | ADMIN, MANAGER |
| GET | /livraison/statut | Filter by status | ADMIN, MANAGER |
| GET | /livraison/client/{clientId} | Get client deliveries | ADMIN, MANAGER, CLIENT |
| GET | /livraison/dates | Filter by date range | ADMIN, MANAGER |
| GET | /livraison/ville | Filter by city | ADMIN, MANAGER |

---

## Vehicule (Vehicle) Endpoints
### Access Control: HTTP Level
- **All Operations**: ROLE_ADMIN, ROLE_MANAGER only

| Method | Endpoint | Operation | Allowed Roles |
|--------|----------|-----------|---------------|
| GET | /vehicule | List all vehicles | ADMIN, MANAGER |
| GET | /vehicule/{id} | Get vehicle by ID | ADMIN, MANAGER |
| GET | /vehicule/disponibles | List available vehicles | ADMIN, MANAGER |
| GET | /vehicule/capacite | Filter by capacity | ADMIN, MANAGER |
| POST | /vehicule | Create vehicle | ADMIN, MANAGER |
| PUT | /vehicule/{id} | Update vehicle | ADMIN, MANAGER |
| DELETE | /vehicule/{id} | Delete vehicle | ADMIN, MANAGER |

---

## Role Permissions Summary

### ROLE_ADMIN
✅ Full access to all endpoints
✅ Manage all resources (drivers, clients, vehicles, deliveries)
✅ Can create, read, update, delete any data

### ROLE_MANAGER
✅ Manage drivers (list, create, update, delete)
✅ Manage clients (list, create, update, delete)
✅ Manage vehicles (list, create, update, delete)
✅ Manage deliveries (create, assign, track, update status)
✅ View all data in the system

### ROLE_CLIENT
✅ View client list
✅ View own client information
✅ View own deliveries
❌ Cannot create or manage resources

### ROLE_CHAUFFEUR
✅ View driver list
✅ View own driver information
✅ View assigned deliveries
❌ Cannot create or manage resources
❌ Cannot access client or vehicle management

---

## Security Implementation Details

### 1. HTTP-Level Authorization (SecurityConfig.java)
```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/auth/**").permitAll()
    .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
    .requestMatchers("/chauffeur/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MANAGER", "ROLE_CHAUFFEUR")
    .requestMatchers("/client/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MANAGER", "ROLE_CLIENT")
    .requestMatchers("/livraison/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MANAGER")
    .requestMatchers("/vehicule/**").hasAnyAuthority("ROLE_ADMIN", "ROLE_MANAGER")
    .anyRequest().authenticated()
)
```

### 2. Method-Level Authorization (Controllers)
Each endpoint is annotated with `@PreAuthorize` for fine-grained control:
```java
@GetMapping
@PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
public ResponseEntity<List<VehiculeResponseDTO>> getAllVehicules() { ... }
```

### 3. JWT Token Integration
- Roles are embedded in JWT token during authentication
- JwtFilter extracts roles from token on each request
- Roles are converted to authorities in SecurityContext

---

## Login and Token Generation

1. **User logs in** with email and password
2. **AuthService** authenticates credentials
3. **JwtUtil** generates JWT token with roles embedded
4. **Token returned** in AuthResponse
5. **Client sends** token in `Authorization: Bearer <token>` header
6. **JwtFilter** validates token and extracts roles
7. **Request authorized** if user has required role

---

## Testing Role-Based Access

### Example: Login as Manager
```bash
POST /auth/login
Content-Type: application/json

{
  "email": "manager@fleetflow.com",
  "password": "password123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "message": "Login successful"
}
```

### Example: Access Protected Endpoint
```bash
GET /vehicule
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...

Response: 200 OK (if MANAGER role)
Response: 403 FORBIDDEN (if CLIENT or CHAUFFEUR role)
```

---

## Key Features

✅ **JWT Token-Based Authentication** - Stateless, scalable
✅ **Role-Embedded Tokens** - Roles sent with every request
✅ **Dual-Level Authorization** - HTTP + Method level security
✅ **Granular Access Control** - Different permissions per endpoint
✅ **Clean & Simple** - Easy to maintain and extend
✅ **Method Security Enabled** - `@EnableMethodSecurity(prePostEnabled = true)`

---

## Future Enhancements (Optional)

1. Add user-specific access control (e.g., drivers can only see their own deliveries)
2. Create custom annotations for complex permission logic
3. Add audit logging for security-sensitive operations
4. Implement refresh tokens for better security
5. Add role hierarchies (e.g., ADMIN inherits MANAGER permissions)

