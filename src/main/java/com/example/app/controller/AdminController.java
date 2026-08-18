package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.service.TaskService;
import com.example.app.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/admin") @Tag(name = "Admin")
public class AdminController {
    private final UserService userService; private final TaskService taskService;
    public AdminController(UserService userService, TaskService taskService) { this.userService=userService; this.taskService=taskService; }
    @GetMapping("/users") @Operation(summary = "Admin: view all users")
    public ResponseEntity<Page<UserResponse>> users(@RequestParam(defaultValue="0") int offset, @RequestParam(defaultValue="20") int limit) { return ResponseEntity.ok(userService.findAll(PageUtil.offset(offset, limit, "createdAt", "desc", Set.of("createdAt", "email", "name")))); }
    @GetMapping("/users/{id}") @Operation(summary = "Admin: view a specific user")
    public ResponseEntity<UserResponse> user(@PathVariable Long id) { return ResponseEntity.ok(userService.findById(id)); }
    @PutMapping("/users/{id}") @Operation(summary = "Admin: update user information")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody AdminUserUpdateRequest request) { return ResponseEntity.ok(userService.adminUpdate(id, request)); }
    @PatchMapping("/users/{id}/activate") @Operation(summary = "Admin: activate a user")
    public ResponseEntity<UserResponse> activate(@PathVariable Long id) { return ResponseEntity.ok(userService.setActive(id, true)); }
    @PatchMapping("/users/{id}/deactivate") @Operation(summary = "Admin: deactivate a user")
    public ResponseEntity<UserResponse> deactivate(@PathVariable Long id) { return ResponseEntity.ok(userService.setActive(id, false)); }
    @DeleteMapping("/users/{id}") @Operation(summary = "Admin: delete a user")
    public ResponseEntity<ApiMessageResponse> deleteUser(@PathVariable Long id) { userService.adminDelete(id); return ResponseEntity.ok(new ApiMessageResponse("User deleted")); }
    @GetMapping("/tasks") @Operation(summary = "Admin: view all tasks")
    public ResponseEntity<Page<TaskResponse>> tasks(@RequestParam(defaultValue="0") int offset, @RequestParam(defaultValue="20") int limit, @RequestParam(defaultValue="createdAt") String sortBy, @RequestParam(defaultValue="desc") String direction) { return ResponseEntity.ok(taskService.adminList(PageUtil.offset(offset, limit, sortBy, direction, Set.of("createdAt", "dueDate", "title")))); }
    @DeleteMapping("/tasks/{id}") @Operation(summary = "Admin: delete an inappropriate task")
    public ResponseEntity<ApiMessageResponse> deleteTask(@PathVariable Long id) { taskService.adminDelete(id); return ResponseEntity.ok(new ApiMessageResponse("Task deleted")); }
}
