package com.example.app.dto;

import com.example.app.entity.Notification;
import com.example.app.entity.NotificationType;
import java.time.Instant;

public class NotificationResponse {
    private Long id; private NotificationType type; private String message; private boolean read; private Instant createdAt; private Long userId; private Long taskId;
    public static NotificationResponse from(Notification n) { NotificationResponse r = new NotificationResponse(); r.id=n.getId(); r.type=n.getType(); r.message=n.getMessage(); r.read=n.isReadFlag(); r.createdAt=n.getCreatedAt(); r.userId=n.getUser().getId(); r.taskId=n.getTask()==null?null:n.getTask().getId(); return r; }
    public Long getId(){return id;} public NotificationType getType(){return type;} public String getMessage(){return message;} public boolean isRead(){return read;} public Instant getCreatedAt(){return createdAt;} public Long getUserId(){return userId;} public Long getTaskId(){return taskId;}
}
