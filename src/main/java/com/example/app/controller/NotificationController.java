package com.example.app.controller;

import com.example.app.dto.*;
import com.example.app.service.AuthService;
import com.example.app.service.NotificationService;
import com.example.app.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.Set;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/notifications") @Tag(name = "Notifications")
public class NotificationController {
    private final AuthService authService; private final NotificationService notificationService; private final TaskService taskService;
    public NotificationController(AuthService authService, NotificationService notificationService, TaskService taskService) { this.authService=authService; this.notificationService=notificationService; this.taskService=taskService; }
    @GetMapping @Operation(summary = "List authenticated user's notifications")
    public ResponseEntity<Page<NotificationResponse>> list(@RequestHeader(value="Authorization", required=false) String authorization, @RequestParam(defaultValue="0") int offset, @RequestParam(defaultValue="20") int limit) { return ResponseEntity.ok(notificationService.list(authService.requireUser(authorization), PageUtil.offset(offset, limit, "createdAt", "desc", Set.of("createdAt")))); }
    @GetMapping("/{id}") @Operation(summary = "View a single authenticated user's notification")
    public ResponseEntity<NotificationResponse> get(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { return ResponseEntity.ok(notificationService.get(authService.requireUser(authorization), id)); }
    @PatchMapping("/{id}/read") @Operation(summary = "Mark an authenticated user's notification as read")
    public ResponseEntity<NotificationResponse> read(@RequestHeader(value="Authorization", required=false) String authorization, @PathVariable Long id) { return ResponseEntity.ok(notificationService.markRead(authService.requireUser(authorization), id)); }
    @PostMapping("/due-date-check") @Operation(summary = "Generate task due-date notifications")
    public ResponseEntity<ApiMessageResponse> dueDateCheck() { int count = taskService.createDueDateNotifications(); return ResponseEntity.ok(new ApiMessageResponse("Created due-date notifications for " + count + " task(s)")); }
}
