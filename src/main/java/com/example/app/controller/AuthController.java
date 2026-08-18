package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/auth") @Tag(name = "Authentication")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService=authService; }
    @PostMapping("/register") @Operation(summary = "Register a new user and return a JWT")
    public ResponseEntity<JwtResponse> register(@Valid @RequestBody RegisterRequest request) { return ResponseEntity.ok(authService.register(request)); }
    @PostMapping("/login") @Operation(summary = "Login with email and password and return a JWT")
    public ResponseEntity<JwtResponse> login(@Valid @RequestBody LoginRequest request) { return ResponseEntity.ok(authService.login(request)); }
    @PostMapping("/logout") @Operation(summary = "Logout the current user")
    public ResponseEntity<ApiMessageResponse> logout() { return ResponseEntity.ok(new ApiMessageResponse("Logout successful. Discard the client-side JWT.")); }
}
