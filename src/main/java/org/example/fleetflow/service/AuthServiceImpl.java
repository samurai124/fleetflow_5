package org.example.fleetflow.service;

import lombok.RequiredArgsConstructor;
import org.example.fleetflow.dto.AuthResponse;
import org.example.fleetflow.dto.LoginRequest;
import org.example.fleetflow.dto.RegisterRequest;
import org.example.fleetflow.model.Admin;
import org.example.fleetflow.model.Chauffeur;
import org.example.fleetflow.model.Client;
import org.example.fleetflow.model.Manager;
import org.example.fleetflow.model.User;
import org.example.fleetflow.repository.UserRepository;
import org.example.fleetflow.serviceInterface.AuthService;
import org.example.fleetflow.util.JwtUtil;
import org.example.fleetflow.Enums.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtUtil jwtUtil;


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;


    @Override
    public ResponseEntity<AuthResponse> login(LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );

            UserDetails userDetails = (UserDetails) auth.getPrincipal();
            String token = jwtUtil.generateToken(userDetails);

            return ResponseEntity.ok(new AuthResponse(token, "Login successful"));
        } catch (Exception e) {
            return ResponseEntity.status(401).body(new AuthResponse(null, "Invalid credentials"));
        }
    }



    @Override
    public ResponseEntity<AuthResponse> register(RegisterRequest request) {
        try {
            if (userRepository.findByEmail(request.getEmail()).isPresent()) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new AuthResponse(null, "Email already exists"));
            }

            UserRole role = UserRole.valueOf("ROLE_" + request.getRole().toUpperCase());

            User user = switch (role) {
                case ROLE_CLIENT -> new Client();
                case ROLE_CHAUFFEUR -> new Chauffeur();
                case ROLE_ADMIN -> new Admin();
                case ROLE_MANAGER -> new Manager();
            };
            user.setNom(request.getNom());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRole(role);

            userRepository.save(user);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new AuthResponse(null, "User registered successfully"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new AuthResponse(null, "Invalid role: " + request.getRole()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AuthResponse(null, "Registration failed: " + e.getMessage()));
        }
    }
}
