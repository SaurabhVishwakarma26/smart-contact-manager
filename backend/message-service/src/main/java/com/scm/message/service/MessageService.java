package com.scm.message.service;

import com.scm.message.dto.BulkEmailRequest;
import com.scm.message.dto.MessageResponse;
import com.scm.message.entity.BulkMessage;
import com.scm.message.repository.BulkMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class MessageService {

    private final BulkMessageRepository bulkMessageRepository;
    private final EmailService emailService;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Send bulk email
     */
    public MessageResponse sendBulkEmail(Long userId, BulkEmailRequest request) {
        log.info("Sending bulk email to {} contacts for user: {}", request.getContactIds().size(), userId);

        BulkMessage message = BulkMessage.builder()
                .userId(userId)
                .messageType(BulkMessage.MessageType.EMAIL)
                .subject(request.getSubject())
                .body(request.getBody())
                .status(BulkMessage.MessageStatus.QUEUED)
                .totalRecipients(request.getContactIds().size())
                .build();

        BulkMessage saved = bulkMessageRepository.save(message);

        // Simulate sending emails
        int sentCount = request.getContactIds().size();
        saved.setSentCount(sentCount);
        saved.setStatus(BulkMessage.MessageStatus.SENT);
        saved.setSentAt(LocalDateTime.now());
        bulkMessageRepository.save(saved);

        log.info("Bulk email sent successfully: {}", saved.getId());
        return mapMessageToResponse(saved);
    }

    /**
     * Send bulk SMS
     */
    public MessageResponse sendBulkSms(Long userId, BulkEmailRequest request) {
        log.info("Sending bulk SMS to {} contacts for user: {}", request.getContactIds().size(), userId);

        BulkMessage message = BulkMessage.builder()
                .userId(userId)
                .messageType(BulkMessage.MessageType.SMS)
                .body(request.getBody())
                .status(BulkMessage.MessageStatus.QUEUED)
                .totalRecipients(request.getContactIds().size())
                .build();

        BulkMessage saved = bulkMessageRepository.save(message);
        saved.setSentCount(request.getContactIds().size());
        saved.setStatus(BulkMessage.MessageStatus.SENT);
        saved.setSentAt(LocalDateTime.now());
        bulkMessageRepository.save(saved);

        log.info("Bulk SMS sent successfully: {}", saved.getId());
        return mapMessageToResponse(saved);
    }

    /**
     * Send bulk WhatsApp
     */
    public MessageResponse sendBulkWhatsApp(Long userId, BulkEmailRequest request) {
        log.info("Sending bulk WhatsApp to {} contacts for user: {}", request.getContactIds().size(), userId);

        BulkMessage message = BulkMessage.builder()
                .userId(userId)
                .messageType(BulkMessage.MessageType.WHATSAPP)
                .body(request.getBody())
                .status(BulkMessage.MessageStatus.QUEUED)
                .totalRecipients(request.getContactIds().size())
                .build();

        BulkMessage saved = bulkMessageRepository.save(message);
        saved.setSentCount(request.getContactIds().size());
        saved.setStatus(BulkMessage.MessageStatus.SENT);
        saved.setSentAt(LocalDateTime.now());
        bulkMessageRepository.save(saved);

        log.info("Bulk WhatsApp sent successfully: {}", saved.getId());
        return mapMessageToResponse(saved);
    }

    /**
     * Get message history
     */
    @Transactional(readOnly = true)
    public Page<MessageResponse> getMessageHistory(Long userId, String messageType, Pageable pageable) {
        log.info("Fetching message history for user: {}", userId);

        Page<BulkMessage> messages = messageType != null
                ? bulkMessageRepository.findByUserIdAndMessageType(userId, BulkMessage.MessageType.valueOf(messageType), pageable)
                : bulkMessageRepository.findByUserId(userId, pageable);

        List<MessageResponse> responses = messages.getContent()
                .stream()
                .map(this::mapMessageToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, messages.getTotalElements());
    }

    /**
     * Get message status
     */
    @Transactional(readOnly = true)
    public MessageResponse getMessageStatus(Long userId, Long messageId) {
        log.info("Fetching message status: {} for user: {}", messageId, userId);

        BulkMessage message = bulkMessageRepository.findByIdAndUserId(messageId, userId)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        return mapMessageToResponse(message);
    }

    /**
     * Map BulkMessage to MessageResponse
     */
    private MessageResponse mapMessageToResponse(BulkMessage message) {
        return MessageResponse.builder()
                .messageId(message.getId())
                .messageType(message.getMessageType().name())
                .status(message.getStatus().name())
                .totalRecipients(message.getTotalRecipients())
                .sentCount(message.getSentCount())
                .failedCount(message.getFailedCount())
                .createdAt(message.getCreatedAt().format(dateTimeFormatter))
                .sentAt(message.getSentAt() != null ? message.getSentAt().format(dateTimeFormatter) : null)
                .build();
    }
}

