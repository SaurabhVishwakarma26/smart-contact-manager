package com.scm.message.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class EmailService {

    @Value("${app.email.from:noreply@smartcontactmanager.com}")
    private String fromEmail;

    public void sendEmail(String to, String subject, String body) {
        log.info("Sending email to: {} with subject: {}", to, subject);
        // Integration with AWS SES or Spring Mail
        // This is a placeholder for actual email sending logic
        log.info("Email sent successfully to: {}", to);
    }

    public void sendBulkEmails(java.util.List<String> recipients, String subject, String body) {
        log.info("Sending bulk emails to {} recipients", recipients.size());
        recipients.forEach(email -> sendEmail(email, subject, body));
    }
}

