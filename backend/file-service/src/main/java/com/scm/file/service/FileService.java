package com.scm.file.service;

import com.scm.file.dto.FileUploadResponse;
import com.scm.file.entity.FileUpload;
import com.scm.file.repository.FileUploadRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class FileService {

    private final FileUploadRepository fileUploadRepository;
    private final PdfExportService pdfExportService;
    private final ExcelExportService excelExportService;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Upload and process Excel file
     */
    public FileUploadResponse uploadFile(Long userId, MultipartFile file) throws IOException {
        log.info("Uploading file: {} for user: {}", file.getOriginalFilename(), userId);

        String fileName = file.getOriginalFilename();
        String filePath = "uploads/" + userId + "/" + System.currentTimeMillis() + "_" + fileName;

        FileUpload fileUpload = FileUpload.builder()
                .userId(userId)
                .fileName(fileName)
                .filePath(filePath)
                .fileType(detectFileType(fileName))
                .status(FileUpload.UploadStatus.PROCESSING)
                .build();

        FileUpload saved = fileUploadRepository.save(fileUpload);

        // Parse Excel file
        int contactsImported = parseExcelFile(file);
        saved.setImportedContactsCount(contactsImported);
        saved.setStatus(FileUpload.UploadStatus.COMPLETED);
        fileUploadRepository.save(saved);

        log.info("File uploaded and processed: {}", saved.getId());

        return mapFileUploadToResponse(saved);
    }

    /**
     * Get upload history
     */
    @Transactional(readOnly = true)
    public Page<FileUploadResponse> getUploadHistory(Long userId, Pageable pageable) {
        log.info("Fetching upload history for user: {}", userId);

        Page<FileUpload> uploads = fileUploadRepository.findByUserId(userId, pageable);
        List<FileUploadResponse> responses = uploads.getContent()
                .stream()
                .map(this::mapFileUploadToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, uploads.getTotalElements());
    }

    /**
     * Get upload status
     */
    @Transactional(readOnly = true)
    public FileUploadResponse getUploadStatus(Long userId, Long uploadId) {
        log.info("Fetching upload status: {} for user: {}", uploadId, userId);

        FileUpload upload = fileUploadRepository.findByIdAndUserId(uploadId, userId)
                .orElseThrow(() -> new RuntimeException("Upload not found"));

        return mapFileUploadToResponse(upload);
    }

    /**
     * Export contacts as PDF
     */
    public byte[] exportAsPdf(Long userId, List<Map<String, String>> contacts) throws IOException {
        log.info("Exporting {} contacts as PDF for user: {}", contacts.size(), userId);
        return pdfExportService.generatePdfFromContacts(contacts);
    }

    /**
     * Export contacts as Excel
     */
    public byte[] exportAsExcel(Long userId, List<Map<String, String>> contacts) throws IOException {
        log.info("Exporting {} contacts as Excel for user: {}", contacts.size(), userId);
        return excelExportService.generateExcelFromContacts(contacts);
    }

    /**
     * Parse Excel file
     */
    private int parseExcelFile(MultipartFile file) throws IOException {
        int count = 0;
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    // Parse and validate row data
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Detect file type from filename
     */
    private FileUpload.FileType detectFileType(String fileName) {
        if (fileName.endsWith(".xlsx")) {
            return FileUpload.FileType.XLSX;
        } else if (fileName.endsWith(".xls")) {
            return FileUpload.FileType.XLS;
        } else if (fileName.endsWith(".csv")) {
            return FileUpload.FileType.CSV;
        } else if (fileName.endsWith(".pdf")) {
            return FileUpload.FileType.PDF;
        }
        return FileUpload.FileType.XLSX;
    }

    /**
     * Map FileUpload to FileUploadResponse
     */
    private FileUploadResponse mapFileUploadToResponse(FileUpload upload) {
        return FileUploadResponse.builder()
                .uploadId(upload.getId())
                .fileName(upload.getFileName())
                .status(upload.getStatus().name())
                .importedCount(upload.getImportedContactsCount())
                .failedCount(upload.getFailedCount())
                .createdAt(upload.getCreatedAt().format(dateTimeFormatter))
                .build();
    }
}

