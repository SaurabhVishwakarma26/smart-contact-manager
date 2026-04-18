package com.scm.group.repository;

import com.scm.group.entity.GroupContact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupContactRepository extends JpaRepository<GroupContact, GroupContact.GroupContactId> {
    List<GroupContact> findByIdGroupId(Long groupId);
    void deleteByIdGroupIdAndIdContactId(Long groupId, Long contactId);
    void deleteByIdGroupId(Long groupId);
}

