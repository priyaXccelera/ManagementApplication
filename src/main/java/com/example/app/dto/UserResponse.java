package com.example.app.dto;

import com.example.app.entity.AppUser;
import com.example.app.entity.Role;
import java.time.Instant;

public class UserResponse {
    private Long id; private String name; private String email; private Role role; private boolean active; private Instant createdAt; private Instant updatedAt;
    public static UserResponse from(AppUser user) {
        UserResponse r = new UserResponse(); r.id = user.getId(); r.name = user.getName(); r.email = user.getEmail(); r.role = user.getRole(); r.active = user.isActive(); r.createdAt = user.getCreatedAt(); r.updatedAt = user.getUpdatedAt(); return r;
    }
    public Long getId() { return id; } public String getName() { return name; } public String getEmail() { return email; } public Role getRole() { return role; } public boolean isActive() { return active; } public Instant getCreatedAt() { return createdAt; } public Instant getUpdatedAt() { return updatedAt; }
}
