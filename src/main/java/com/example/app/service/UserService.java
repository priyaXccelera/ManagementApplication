package com.example.app.service;

import com.example.app.dto.*;
import com.example.app.entity.AppUser;
import com.example.app.entity.NotificationType;
import com.example.app.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository; private final PasswordEncoder passwordEncoder; private final NotificationService notificationService;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, NotificationService notificationService) { this.userRepository=userRepository; this.passwordEncoder=passwordEncoder; this.notificationService=notificationService; }
    public Page<UserResponse> findAll(Pageable pageable) { return userRepository.findAll(pageable).map(UserResponse::from); }
    public UserResponse findById(Long id) { return UserResponse.from(userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"))); }
    @Transactional public UserResponse updateProfile(AppUser user, UpdateProfileRequest request) {
        userRepository.findByEmailIgnoreCase(request.getEmail()).filter(existing -> !existing.getId().equals(user.getId())).ifPresent(existing -> { throw new BadRequestException("Email is already registered"); });
        user.setName(request.getName()); user.setEmail(request.getEmail().toLowerCase()); return UserResponse.from(userRepository.save(user));
    }
    @Transactional public void changePassword(AppUser user, ChangePasswordRequest request) {
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) throw new BadRequestException("Current password is invalid");
        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword())); AppUser saved = userRepository.save(user);
        notificationService.create(saved, NotificationType.PASSWORD_RESET, "Your password was changed successfully.", null);
    }
    @Transactional public void delete(AppUser user) { userRepository.delete(user); }
    @Transactional public UserResponse adminUpdate(Long id, AdminUserUpdateRequest request) {
        AppUser user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
        user.setName(request.getName()); user.setEmail(request.getEmail().toLowerCase()); user.setRole(request.getRole()); user.setActive(request.isActive()); return UserResponse.from(userRepository.save(user));
    }
    @Transactional public UserResponse setActive(Long id, boolean active) { AppUser user = userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found")); user.setActive(active); return UserResponse.from(userRepository.save(user)); }
    @Transactional public void adminDelete(Long id) { userRepository.delete(userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"))); }
}
