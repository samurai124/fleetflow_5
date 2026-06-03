package org.example.fleetflow.serviceInterface;

import org.example.fleetflow.dto.AuthResponse;
import org.example.fleetflow.dto.LoginRequest;
import org.example.fleetflow.dto.RegisterRequest;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    ResponseEntity<AuthResponse> login(LoginRequest request);
    ResponseEntity<AuthResponse> register(RegisterRequest request);
}
