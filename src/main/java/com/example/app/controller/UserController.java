package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.entity.AppUser;
import com.example.app.service.AuthService;
import com.example.app.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/users") @Tag(name = "Users")
public class UserController {
    private final AuthService authService; private final UserService userService;
    public UserController(AuthService authService, UserService userService) { this.authService=authService; this.userService=userService; }
    @GetMapping("/me") @Operation(summary = "View authenticated user profile")
    public ResponseEntity<UserResponse> profile(@RequestHeader(value="Authorization", required=false) String authorization) { return ResponseEntity.ok(UserResponse.from(authService.requireUser(authorization))); }
    @PutMapping("/me") @Operation(summary = "Update authenticated user profile")
    public ResponseEntity<UserResponse> update(@RequestHeader(value="Authorization", required=false) String authorization, @Valid @RequestBody UpdateProfileRequest request) { AppUser user=authService.requireUser(authorization); return ResponseEntity.ok(userService.updateProfile(user, request)); }
    @PatchMapping("/me/password") @Operation(summary = "Change authenticated user password")
    public ResponseEntity<ApiMessageResponse> changePassword(@RequestHeader(value="Authorization", required=false) String authorization, @Valid @RequestBody ChangePasswordRequest request) { userService.changePassword(authService.requireUser(authorization), request); return ResponseEntity.ok(new ApiMessageResponse("Password changed")); }
    @DeleteMapping("/me") @Operation(summary = "Delete authenticated user account")
    public ResponseEntity<ApiMessageResponse> delete(@RequestHeader(value="Authorization", required=false) String authorization) { userService.delete(authService.requireUser(authorization)); return ResponseEntity.ok(new ApiMessageResponse("Account deleted")); }
}
