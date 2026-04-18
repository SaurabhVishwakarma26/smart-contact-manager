package com.scm.message.controller;

import com.scm.message.dto.BulkEmailRequest;
import com.scm.message.dto.MessageResponse;
import com.scm.message.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/messages")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Messages", description = "Bulk messaging endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class MessageController {

    private final MessageService messageService;

    /**
     * Send bulk email
     */
    @PostMapping("/bulk-email")
    @Operation(summary = "Send bulk email", description = "Send email to multiple contacts")
    public ResponseEntity<MessageResponse> sendBulkEmail(
            Authentication authentication,
            @Valid @RequestBody BulkEmailRequest request) {
        log.info("Sending bulk email for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        MessageResponse response = messageService.sendBulkEmail(userId, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    /**
     * Send bulk SMS
     */
    @PostMapping("/bulk-sms")
    @Operation(summary = "Send bulk SMS", description = "Send SMS to multiple contacts")
    public ResponseEntity<MessageResponse> sendBulkSms(
            Authentication authentication,
            @Valid @RequestBody BulkEmailRequest request) {
        log.info("Sending bulk SMS for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        MessageResponse response = messageService.sendBulkSms(userId, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    /**
     * Send bulk WhatsApp
     */
    @PostMapping("/bulk-whatsapp")
    @Operation(summary = "Send bulk WhatsApp", description = "Send WhatsApp messages to multiple contacts")
    public ResponseEntity<MessageResponse> sendBulkWhatsApp(
            Authentication authentication,
            @Valid @RequestBody BulkEmailRequest request) {
        log.info("Sending bulk WhatsApp for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        MessageResponse response = messageService.sendBulkWhatsApp(userId, request);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    /**
     * Get message history
     */
    @GetMapping("/history")
    @Operation(summary = "Get message history", description = "Retrieve sent messages history")
    public ResponseEntity<Page<MessageResponse>> getMessageHistory(
            Authentication authentication,
            @RequestParam(required = false) String messageType,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching message history for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size);
        Page<MessageResponse> response = messageService.getMessageHistory(userId, messageType, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get message status
     */
    @GetMapping("/{messageId}/status")
    @Operation(summary = "Get message status", description = "Check the status of a sent message")
    public ResponseEntity<MessageResponse> getMessageStatus(
            Authentication authentication,
            @PathVariable Long messageId) {
        log.info("Checking message status: {}", messageId);
        Long userId = getUserIdFromToken(authentication);
        MessageResponse response = messageService.getMessageStatus(userId, messageId);
        return ResponseEntity.ok(response);
    }

    private Long getUserIdFromToken(Authentication authentication) {
        return 1L;
    }
}

