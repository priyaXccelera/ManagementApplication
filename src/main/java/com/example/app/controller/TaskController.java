package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.entity.*;
import com.example.app.service.AuthService;
import com.example.app.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/tasks") @Tag(name = "Tasks")
public class TaskController {
    private final AuthService authService; private final TaskService taskService;
    public TaskController(AuthService authService, TaskService taskService) { this.authService=authService; this.taskService=taskService; }
    @PostMapping @Operation(summary = "Create a task for the authenticated user")
    public ResponseEntity<TaskResponse> create(@RequestHeader(value="Authorization", required=false) String authorization, @Valid @RequestBody TaskRequest request) { return ResponseEntity.ok(taskService.create(authService.requireUser(authorization), request)); }
    @GetMapping @Operation(summary = "List authenticated user's tasks with filtering, sorting, and offset pagination")
    public ResponseEntity<Page<TaskResponse>> list(@RequestHeader(value="Authorization", required=false) String authorization, @RequestParam(required=false) TaskStatus status, @RequestParam(required=false) TaskPriority priority, @RequestParam(required=false) String search, @RequestParam(defaultValue="0") int offset, @RequestParam(defaultValue="20") int limit, @RequestParam(defaultValue="createdAt") String sortBy, @RequestParam(defaultValue="desc") String direction) { return ResponseEntity.ok(taskService.listForUser(authService.requireUser(authorization), status, priority, search, PageUtil.offset(offset, limit, sortBy, direction, Set.of("createdAt", "dueDate", "title")))); }
    @GetMapping("/{id}") @Operation(summary = "View a single authenticated user's task")
    public ResponseEntity<TaskResponse> get(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { return ResponseEntity.ok(taskService.getForUser(authService.requireUser(authorization), id)); }
    @PutMapping("/{id}") @Operation(summary = "Update a task owned by the authenticated user")
    public ResponseEntity<TaskResponse> update(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id, @Valid @RequestBody TaskRequest request) { return ResponseEntity.ok(taskService.updateForUser(authService.requireUser(authorization), id, request)); }
    @DeleteMapping("/{id}") @Operation(summary = "Delete a task owned by the authenticated user")
    public ResponseEntity<ApiMessageResponse> delete(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { taskService.deleteForUser(authService.requireUser(authorization), id); return ResponseEntity.ok(new ApiMessageResponse("Task deleted")); }
    @PatchMapping("/{id}/complete") @Operation(summary = "Mark a task as completed")
    public ResponseEntity<TaskResponse> complete(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { return ResponseEntity.ok(taskService.mark(authService.requireUser(authorization), id, TaskStatus.COMPLETED)); }
    @PatchMapping("/{id}/pending") @Operation(summary = "Mark a task as pending")
    public ResponseEntity<TaskResponse> pending(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { return ResponseEntity.ok(taskService.mark(authService.requireUser(authorization), id, TaskStatus.PENDING)); }
}
