package com.scm.message.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageResponse {
    private Long messageId;
    private String messageType;
    private String status;
    private Integer totalRecipients;
    private Integer sentCount;
    private Integer failedCount;
    private String createdAt;
    private String sentAt;
}

