package com.scm.file.controller;

import com.scm.file.dto.FileUploadResponse;
import com.scm.file.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Files", description = "File upload and export endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class FileController {

    private final FileService fileService;

    /**
     * Upload Excel file
     */
    @PostMapping("/upload-excel")
    @Operation(summary = "Upload Excel file", description = "Upload and process Excel file with contacts")
    public ResponseEntity<FileUploadResponse> uploadExcel(
            Authentication authentication,
            @RequestParam("file") MultipartFile file) throws IOException {
        log.info("Uploading Excel file: {}", file.getOriginalFilename());
        Long userId = getUserIdFromToken(authentication);
        FileUploadResponse response = fileService.uploadFile(userId, file);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    /**
     * Get upload history
     */
    @GetMapping("/upload-history")
    @Operation(summary = "Get upload history", description = "Retrieve file upload history")
    public ResponseEntity<Page<FileUploadResponse>> getUploadHistory(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching upload history for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size);
        Page<FileUploadResponse> response = fileService.getUploadHistory(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get upload status
     */
    @GetMapping("/{uploadId}/status")
    @Operation(summary = "Get upload status", description = "Check the status of an upload")
    public ResponseEntity<FileUploadResponse> getUploadStatus(
            Authentication authentication,
            @PathVariable Long uploadId) {
        log.info("Checking upload status: {}", uploadId);
        Long userId = getUserIdFromToken(authentication);
        FileUploadResponse response = fileService.getUploadStatus(userId, uploadId);
        return ResponseEntity.ok(response);
    }

    /**
     * Export as PDF
     */
    @GetMapping("/export-pdf")
    @Operation(summary = "Export as PDF", description = "Export selected contacts as PDF")
    public ResponseEntity<byte[]> exportPdf(
            Authentication authentication) throws IOException {
        log.info("Exporting contacts as PDF");
        Long userId = getUserIdFromToken(authentication);

        // Mock data - in real scenario, fetch from Contact Service
        java.util.List<Map<String, String>> contacts = new java.util.ArrayList<>();
        Map<String, String> contact = new HashMap<>();
        contact.put("name", "John Doe");
        contact.put("email", "john@example.com");
        contact.put("phone", "+1-234-567-8900");
        contact.put("gender", "MALE");
        contacts.add(contact);

        byte[] pdfContent = fileService.exportAsPdf(userId, contacts);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header("Content-Disposition", "attachment; filename=contacts.pdf")
                .body(pdfContent);
    }

    /**
     * Export as Excel
     */
    @GetMapping("/download-contacts")
    @Operation(summary = "Download contacts as Excel", description = "Export selected contacts as Excel")
    public ResponseEntity<byte[]> exportExcel(
            Authentication authentication) throws IOException {
        log.info("Exporting contacts as Excel");
        Long userId = getUserIdFromToken(authentication);

        // Mock data
        java.util.List<Map<String, String>> contacts = new java.util.ArrayList<>();
        Map<String, String> contact = new HashMap<>();
        contact.put("name", "Jane Smith");
        contact.put("email", "jane@example.com");
        contact.put("phone", "+1-987-654-3210");
        contact.put("gender", "FEMALE");
        contacts.add(contact);

        byte[] excelContent = fileService.exportAsExcel(userId, contacts);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .header("Content-Disposition", "attachment; filename=contacts.xlsx")
                .body(excelContent);
    }

    private Long getUserIdFromToken(Authentication authentication) {
        return 1L;
    }
}

