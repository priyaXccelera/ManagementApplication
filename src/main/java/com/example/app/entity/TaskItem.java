package com.example.app.entity;

import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "TASKS", indexes = {
        @Index(name = "IDX_TASKS_USER", columnList = "USER_ID"),
        @Index(name = "IDX_TASKS_STATUS", columnList = "STATUS"),
        @Index(name = "IDX_TASKS_PRIORITY", columnList = "PRIORITY")
})
@EntityListeners(AuditingEntityListener.class)
public class TaskItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "TITLE", nullable = false, length = 200)
    private String title;
    @Column(name = "DESCRIPTION", length = 2000)
    private String description;
    @Enumerated(EnumType.STRING) @Column(name = "STATUS", nullable = false, length = 20)
    private TaskStatus status = TaskStatus.PENDING;
    @Enumerated(EnumType.STRING) @Column(name = "PRIORITY", nullable = false, length = 20)
    private TaskPriority priority = TaskPriority.MEDIUM;
    @Column(name = "DUE_DATE")
    private LocalDate dueDate;
    @CreatedDate @Column(name = "CREATED_AT", nullable = false, updatable = false)
    private Instant createdAt;
    @LastModifiedDate @Column(name = "UPDATED_AT", nullable = false)
    private Instant updatedAt;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "USER_ID", nullable = false)
    private AppUser user;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public TaskPriority getPriority() { return priority; }
    public void setPriority(TaskPriority priority) { this.priority = priority; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
}
