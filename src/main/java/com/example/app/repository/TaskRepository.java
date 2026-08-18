package com.example.app.repository;

import com.example.app.entity.TaskItem;
import com.example.app.entity.TaskPriority;
import com.example.app.entity.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TaskRepository extends JpaRepository<TaskItem, Long>, JpaSpecificationExecutor<TaskItem> {
    Page<TaskItem> findByUserId(Long userId, Pageable pageable);
    Page<TaskItem> findByUserIdAndStatus(Long userId, TaskStatus status, Pageable pageable);
    Page<TaskItem> findByUserIdAndPriority(Long userId, TaskPriority priority, Pageable pageable);
}
