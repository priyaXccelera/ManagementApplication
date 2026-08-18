package com.example.app.dto;

import com.example.app.entity.TaskPriority;
import com.example.app.entity.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public class TaskRequest {
    @NotBlank @Size(max = 200) private String title;
    @Size(max = 2000) private String description;
    private TaskStatus status = TaskStatus.PENDING;
    @NotNull private TaskPriority priority = TaskPriority.MEDIUM;
    private LocalDate dueDate;
    public String getTitle() { return title; } public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public TaskStatus getStatus() { return status; } public void setStatus(TaskStatus status) { this.status = status; }
    public TaskPriority getPriority() { return priority; } public void setPriority(TaskPriority priority) { this.priority = priority; }
    public LocalDate getDueDate() { return dueDate; } public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
