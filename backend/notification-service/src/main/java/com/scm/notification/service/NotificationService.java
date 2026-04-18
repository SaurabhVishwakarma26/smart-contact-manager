package com.scm.notification.service;

import com.scm.notification.dto.NotificationResponse;
import com.scm.notification.entity.Notification;
import com.scm.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Create notification
     */
    public NotificationResponse createNotification(Long userId, Notification.NotificationType type,
                                                   String title, String message, String data) {
        log.info("Creating notification for user: {} with type: {}", userId, type);

        Notification notification = Notification.builder()
                .userId(userId)
                .type(type)
                .title(title)
                .message(message)
                .data(data)
                .isRead(false)
                .build();

        Notification saved = notificationRepository.save(notification);
        log.info("Notification created: {}", saved.getId());

        return mapNotificationToResponse(saved);
    }

    /**
     * Get notifications for user
     */
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getNotifications(Long userId, Pageable pageable) {
        log.info("Fetching notifications for user: {}", userId);

        Page<Notification> notifications = notificationRepository.findByUserId(userId, pageable);
        List<NotificationResponse> responses = notifications.getContent()
                .stream()
                .map(this::mapNotificationToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, notifications.getTotalElements());
    }

    /**
     * Get unread notifications
     */
    @Transactional(readOnly = true)
    public Page<NotificationResponse> getUnreadNotifications(Long userId, Pageable pageable) {
        log.info("Fetching unread notifications for user: {}", userId);

        Page<Notification> notifications = notificationRepository.findByUserIdAndIsReadFalse(userId, pageable);
        List<NotificationResponse> responses = notifications.getContent()
                .stream()
                .map(this::mapNotificationToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, notifications.getTotalElements());
    }

    /**
     * Mark notification as read
     */
    public NotificationResponse markAsRead(Long userId, Long notificationId) {
        log.info("Marking notification: {} as read for user: {}", notificationId, userId);

        Notification notification = notificationRepository.findByIdAndUserId(notificationId, userId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setIsRead(true);
        Notification updated = notificationRepository.save(notification);

        return mapNotificationToResponse(updated);
    }

    /**
     * Delete notification
     */
    public void deleteNotification(Long userId, Long notificationId) {
        log.info("Deleting notification: {} for user: {}", notificationId, userId);

        Notification notification = notificationRepository.findByIdAndUserId(notificationId, userId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notificationRepository.delete(notification);
    }

    /**
     * Get unread count
     */
    @Transactional(readOnly = true)
    public Long getUnreadCount(Long userId) {
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    /**
     * Map Notification to NotificationResponse
     */
    private NotificationResponse mapNotificationToResponse(Notification notification) {
        return NotificationResponse.builder()
                .id(notification.getId())
                .type(notification.getType().name())
                .title(notification.getTitle())
                .message(notification.getMessage())
                .data(notification.getData())
                .isRead(notification.getIsRead())
                .createdAt(notification.getCreatedAt().format(dateTimeFormatter))
                .build();
    }
}

