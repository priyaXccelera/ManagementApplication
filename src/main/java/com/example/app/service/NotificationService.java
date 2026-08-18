package com.example.app.service;

import com.example.app.dto.NotificationResponse;
import com.example.app.entity.*;
import com.example.app.repository.NotificationRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;
    public NotificationService(NotificationRepository notificationRepository) { this.notificationRepository=notificationRepository; }
    @Transactional public Notification create(AppUser user, NotificationType type, String message, TaskItem task) { Notification n = new Notification(); n.setUser(user); n.setType(type); n.setMessage(message); n.setTask(task); return notificationRepository.save(n); }
    public Page<NotificationResponse> list(AppUser user, Pageable pageable) { return notificationRepository.findByUserId(user.getId(), pageable).map(NotificationResponse::from); }
    public NotificationResponse get(AppUser user, Long id) { Notification n = notificationRepository.findById(id).orElseThrow(() -> new NotFoundException("Notification not found")); ensureOwner(n, user); return NotificationResponse.from(n); }
    @Transactional public NotificationResponse markRead(AppUser user, Long id) { Notification n = notificationRepository.findById(id).orElseThrow(() -> new NotFoundException("Notification not found")); ensureOwner(n, user); n.setReadFlag(true); return NotificationResponse.from(notificationRepository.save(n)); }
    private void ensureOwner(Notification n, AppUser user) { if (!n.getUser().getId().equals(user.getId())) throw new BadRequestException("Notification does not belong to the authenticated user"); }
}
