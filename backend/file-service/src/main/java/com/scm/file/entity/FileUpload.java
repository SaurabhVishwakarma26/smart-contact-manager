package com.scm.file.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "file_uploads")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FileUpload {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String filePath;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private FileType fileType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private UploadStatus status = UploadStatus.PENDING;

    private Integer importedContactsCount = 0;
    private Integer failedCount = 0;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum FileType {
        XLSX, XLS, CSV, PDF
    }

    public enum UploadStatus {
        PENDING, PROCESSING, COMPLETED, FAILED
    }
}

