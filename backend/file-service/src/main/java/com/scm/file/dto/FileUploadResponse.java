package com.scm.file.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileUploadResponse {
    private Long uploadId;
    private String fileName;
    private String status;
    private Integer importedCount;
    private Integer failedCount;
    private String message;
    private String downloadUrl;
    private String createdAt;
}

