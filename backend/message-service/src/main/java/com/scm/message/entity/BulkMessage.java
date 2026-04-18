package com.scm.message.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "bulk_messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BulkMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    private Long groupId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MessageType messageType;

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private MessageStatus status = MessageStatus.PENDING;

    private Integer totalRecipients = 0;
    private Integer sentCount = 0;
    private Integer failedCount = 0;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime sentAt;

    public enum MessageType {
        EMAIL, SMS, WHATSAPP
    }

    public enum MessageStatus {
        PENDING, QUEUED, SENT, FAILED, PARTIALLY_SENT
    }
}

