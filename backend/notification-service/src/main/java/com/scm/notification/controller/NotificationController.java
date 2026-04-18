package com.scm.notification.controller;

import com.scm.notification.dto.NotificationResponse;
import com.scm.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/notifications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Notifications", description = "Notification management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class NotificationController {

    private final NotificationService notificationService;

    /**
     * Get all notifications
     */
    @GetMapping
    @Operation(summary = "Get notifications", description = "Retrieve user notifications")
    public ResponseEntity<Page<NotificationResponse>> getNotifications(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "false") boolean unreadOnly) {
        log.info("Fetching notifications for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size);

        Page<NotificationResponse> response = unreadOnly
                ? notificationService.getUnreadNotifications(userId, pageable)
                : notificationService.getNotifications(userId, pageable);

        return ResponseEntity.ok(response);
    }

    /**
     * Mark notification as read
     */
    @PutMapping("/{id}/read")
    @Operation(summary = "Mark as read", description = "Mark a notification as read")
    public ResponseEntity<NotificationResponse> markAsRead(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Marking notification: {} as read", id);
        Long userId = getUserIdFromToken(authentication);
        NotificationResponse response = notificationService.markAsRead(userId, id);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete notification
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete notification", description = "Delete a notification")
    public ResponseEntity<String> deleteNotification(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Deleting notification: {}", id);
        Long userId = getUserIdFromToken(authentication);
        notificationService.deleteNotification(userId, id);
        return ResponseEntity.ok("Notification deleted successfully");
    }

    /**
     * Get unread count
     */
    @GetMapping("/unread/count")
    @Operation(summary = "Get unread count", description = "Get count of unread notifications")
    public ResponseEntity<Long> getUnreadCount(Authentication authentication) {
        log.info("Getting unread count for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        Long count = notificationService.getUnreadCount(userId);
        return ResponseEntity.ok(count);
    }

    private Long getUserIdFromToken(Authentication authentication) {
        return 1L;
    }
}

