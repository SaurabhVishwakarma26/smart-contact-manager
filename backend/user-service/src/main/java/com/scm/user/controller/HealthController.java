package com.scm.user.controller;

import com.scm.user.dto.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Slf4j
@Tag(name = "Health", description = "Service health check endpoints")
public class HealthController {

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if the user service is running and healthy")
    public ResponseEntity<ApiResponse> health() {
        log.info("Health check request");

        Map<String, Object> healthData = new HashMap<>();
        healthData.put("status", "UP");
        healthData.put("service", "User Service");
        healthData.put("timestamp", LocalDateTime.now());
        healthData.put("version", "1.0.0");

        return ResponseEntity.ok(ApiResponse.builder()
                .message("User service is healthy")
                .success(true)
                .data(healthData)
                .build());
    }
}

