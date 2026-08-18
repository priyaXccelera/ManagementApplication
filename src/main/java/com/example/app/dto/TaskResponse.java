package com.example.app.dto;

import com.example.app.entity.TaskItem;
import com.example.app.entity.TaskPriority;
import com.example.app.entity.TaskStatus;
import java.time.Instant;
import java.time.LocalDate;

public class TaskResponse {
    private Long id; private String title; private String description; private TaskStatus status; private TaskPriority priority; private LocalDate dueDate; private Instant createdAt; private Instant updatedAt; private Long userId;
    public static TaskResponse from(TaskItem task) { TaskResponse r = new TaskResponse(); r.id=task.getId(); r.title=task.getTitle(); r.description=task.getDescription(); r.status=task.getStatus(); r.priority=task.getPriority(); r.dueDate=task.getDueDate(); r.createdAt=task.getCreatedAt(); r.updatedAt=task.getUpdatedAt(); r.userId=task.getUser().getId(); return r; }
    public Long getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;} public TaskStatus getStatus(){return status;} public TaskPriority getPriority(){return priority;} public LocalDate getDueDate(){return dueDate;} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;} public Long getUserId(){return userId;}
}
