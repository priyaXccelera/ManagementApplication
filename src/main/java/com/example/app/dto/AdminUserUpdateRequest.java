package com.example.app.dto;

import com.example.app.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class AdminUserUpdateRequest {
    @NotBlank @Size(max = 120) private String name;
    @NotBlank @Email @Size(max = 180) private String email;
    @NotNull private Role role;
    private boolean active;
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public Role getRole() { return role; } public void setRole(Role role) { this.role = role; }
    public boolean isActive() { return active; } public void setActive(boolean active) { this.active = active; }
}
