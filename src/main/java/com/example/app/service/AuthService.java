package com.example.app.service;

import com.example.app.dto.*;
import com.example.app.entity.AppUser;
import com.example.app.entity.NotificationType;
import com.example.app.entity.Role;
import com.example.app.repository.UserRepository;
import com.example.app.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository userRepository; private final PasswordEncoder passwordEncoder; private final JwtUtil jwtUtil; private final NotificationService notificationService;
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, NotificationService notificationService) { this.userRepository=userRepository; this.passwordEncoder=passwordEncoder; this.jwtUtil=jwtUtil; this.notificationService=notificationService; }
    @Transactional public JwtResponse register(RegisterRequest request) {
        if (userRepository.existsByEmailIgnoreCase(request.getEmail())) throw new BadRequestException("Email is already registered");
        AppUser user = new AppUser(); user.setName(request.getName()); user.setEmail(request.getEmail().toLowerCase()); user.setPasswordHash(passwordEncoder.encode(request.getPassword())); user.setRole(Role.USER); user.setActive(true);
        AppUser saved = userRepository.save(user);
        notificationService.create(saved, NotificationType.WELCOME, "Welcome to Task Management Application, " + saved.getName() + ".", null);
        return new JwtResponse(jwtUtil.generateToken(saved), jwtUtil.getExpirationSeconds(), UserResponse.from(saved));
    }
    public JwtResponse login(LoginRequest request) {
        AppUser user = userRepository.findByEmailIgnoreCase(request.getEmail()).orElseThrow(() -> new BadRequestException("Invalid email or password"));
        if (!user.isActive() || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) throw new BadRequestException("Invalid email or password");
        return new JwtResponse(jwtUtil.generateToken(user), jwtUtil.getExpirationSeconds(), UserResponse.from(user));
    }
    public AppUser requireUser(String authorizationHeader) {
        String token = jwtUtil.resolveToken(authorizationHeader);
        if (token == null || !jwtUtil.isValid(token)) throw new BadRequestException("Valid Bearer token is required");
        return userRepository.findByEmailIgnoreCase(jwtUtil.extractEmail(token)).orElseThrow(() -> new NotFoundException("User not found"));
    }
}
