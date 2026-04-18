package com.scm.group.repository;

import com.scm.group.entity.ContactGroup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<ContactGroup, Long> {
    Page<ContactGroup> findByUserId(Long userId, Pageable pageable);
    Optional<ContactGroup> findByIdAndUserId(Long id, Long userId);
    List<ContactGroup> findByUserId(Long userId);
    boolean existsByGroupNameAndUserId(String groupName, Long userId);
}

