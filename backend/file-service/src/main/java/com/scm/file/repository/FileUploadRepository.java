package com.scm.file.repository;

import com.scm.file.entity.FileUpload;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FileUploadRepository extends JpaRepository<FileUpload, Long> {
    Page<FileUpload> findByUserId(Long userId, Pageable pageable);
    Optional<FileUpload> findByIdAndUserId(Long id, Long userId);
}

