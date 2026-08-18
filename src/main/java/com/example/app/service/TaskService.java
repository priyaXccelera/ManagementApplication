package com.example.app.service;

import com.example.app.dto.TaskRequest;
import com.example.app.dto.TaskResponse;
import com.example.app.entity.*;
import com.example.app.repository.TaskRepository;
import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {
    private final TaskRepository taskRepository; private final NotificationService notificationService;
    public TaskService(TaskRepository taskRepository, NotificationService notificationService) { this.taskRepository=taskRepository; this.notificationService=notificationService; }
    @Transactional public TaskResponse create(AppUser user, TaskRequest request) { TaskItem t = new TaskItem(); apply(t, request); t.setUser(user); return TaskResponse.from(taskRepository.save(t)); }
    public Page<TaskResponse> listForUser(AppUser user, TaskStatus status, TaskPriority priority, String search, Pageable pageable) { return taskRepository.findAll(spec(user.getId(), status, priority, search), pageable).map(TaskResponse::from); }
    public TaskResponse getForUser(AppUser user, Long id) { TaskItem t = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task not found")); ensureOwner(t, user); return TaskResponse.from(t); }
    @Transactional public TaskResponse updateForUser(AppUser user, Long id, TaskRequest request) { TaskItem t = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task not found")); ensureOwner(t, user); apply(t, request); return TaskResponse.from(taskRepository.save(t)); }
    @Transactional public void deleteForUser(AppUser user, Long id) { TaskItem t = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task not found")); ensureOwner(t, user); taskRepository.delete(t); }
    @Transactional public TaskResponse mark(AppUser user, Long id, TaskStatus status) { TaskItem t = taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task not found")); ensureOwner(t, user); t.setStatus(status); return TaskResponse.from(taskRepository.save(t)); }
    public Page<TaskResponse> adminList(Pageable pageable) { return taskRepository.findAll(pageable).map(TaskResponse::from); }
    @Transactional public void adminDelete(Long id) { taskRepository.delete(taskRepository.findById(id).orElseThrow(() -> new NotFoundException("Task not found"))); }
    @Transactional public int createDueDateNotifications() { List<TaskItem> due = taskRepository.findAll((root, query, cb) -> cb.and(cb.equal(root.get("status"), TaskStatus.PENDING), cb.lessThanOrEqualTo(root.get("dueDate"), LocalDate.now().plusDays(1)))); due.forEach(t -> notificationService.create(t.getUser(), NotificationType.TASK_DUE_DATE, "Task due soon: " + t.getTitle(), t)); return due.size(); }
    private void apply(TaskItem t, TaskRequest r) { t.setTitle(r.getTitle()); t.setDescription(r.getDescription()); t.setStatus(r.getStatus() == null ? TaskStatus.PENDING : r.getStatus()); t.setPriority(r.getPriority() == null ? TaskPriority.MEDIUM : r.getPriority()); t.setDueDate(r.getDueDate()); }
    private void ensureOwner(TaskItem t, AppUser user) { if (!t.getUser().getId().equals(user.getId())) throw new BadRequestException("Task does not belong to the authenticated user"); }
    private Specification<TaskItem> spec(Long userId, TaskStatus status, TaskPriority priority, String search) { return (root, query, cb) -> { List<Predicate> predicates = new ArrayList<>(); predicates.add(cb.equal(root.get("user").get("id"), userId)); if (status != null) predicates.add(cb.equal(root.get("status"), status)); if (priority != null) predicates.add(cb.equal(root.get("priority"), priority)); if (search != null && !search.isBlank()) predicates.add(cb.like(cb.lower(root.get("title")), "%" + search.toLowerCase() + "%")); return cb.and(predicates.toArray(new Predicate[0])); }; }
}
