package com.scm.message.repository;

import com.scm.message.entity.BulkMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BulkMessageRepository extends JpaRepository<BulkMessage, Long> {
    Page<BulkMessage> findByUserId(Long userId, Pageable pageable);
    Optional<BulkMessage> findByIdAndUserId(Long id, Long userId);
    Page<BulkMessage> findByUserIdAndMessageType(Long userId, BulkMessage.MessageType messageType, Pageable pageable);
}

