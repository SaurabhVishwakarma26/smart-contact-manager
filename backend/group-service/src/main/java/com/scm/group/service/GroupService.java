package com.scm.group.service;

import com.scm.group.dto.AddContactsRequest;
import com.scm.group.dto.CreateGroupRequest;
import com.scm.group.dto.GroupResponse;
import com.scm.group.entity.ContactGroup;
import com.scm.group.entity.GroupContact;
import com.scm.group.repository.GroupContactRepository;
import com.scm.group.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupContactRepository groupContactRepository;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Create a new group
     */
    public GroupResponse createGroup(Long userId, CreateGroupRequest request) {
        log.info("Creating group for user: {}", userId);

        ContactGroup group = ContactGroup.builder()
                .userId(userId)
                .groupName(request.getGroupName())
                .description(request.getDescription())
                .build();

        ContactGroup savedGroup = groupRepository.save(group);
        log.info("Group created successfully: {}", savedGroup.getId());

        return mapGroupToResponse(savedGroup);
    }

    /**
     * Get group by ID
     */
    @Transactional(readOnly = true)
    public GroupResponse getGroupById(Long userId, Long groupId) {
        log.info("Fetching group: {} for user: {}", groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> {
                    log.warn("Group not found: {}", groupId);
                    return new RuntimeException("Group not found");
                });

        return mapGroupToResponse(group);
    }

    /**
     * Get all groups for a user
     */
    @Transactional(readOnly = true)
    public Page<GroupResponse> getAllGroups(Long userId, Pageable pageable) {
        log.info("Fetching all groups for user: {}", userId);

        Page<ContactGroup> groups = groupRepository.findByUserId(userId, pageable);
        List<GroupResponse> responses = groups.getContent()
                .stream()
                .map(this::mapGroupToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, groups.getTotalElements());
    }

    /**
     * Update group
     */
    public GroupResponse updateGroup(Long userId, Long groupId, CreateGroupRequest request) {
        log.info("Updating group: {} for user: {}", groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        group.setGroupName(request.getGroupName());
        group.setDescription(request.getDescription());

        ContactGroup updatedGroup = groupRepository.save(group);
        log.info("Group updated successfully: {}", groupId);

        return mapGroupToResponse(updatedGroup);
    }

    /**
     * Delete group
     */
    public void deleteGroup(Long userId, Long groupId) {
        log.info("Deleting group: {} for user: {}", groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        groupContactRepository.deleteByIdGroupId(groupId);
        groupRepository.delete(group);

        log.info("Group deleted successfully: {}", groupId);
    }

    /**
     * Add contacts to group
     */
    public GroupResponse addContactsToGroup(Long userId, Long groupId, AddContactsRequest request) {
        log.info("Adding {} contacts to group: {} for user: {}", request.getContactIds().size(), groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        request.getContactIds().forEach(contactId -> {
            GroupContact groupContact = GroupContact.builder()
                    .id(GroupContact.GroupContactId.builder()
                            .groupId(groupId)
                            .contactId(contactId)
                            .build())
                    .build();
            groupContactRepository.save(groupContact);
        });

        log.info("Contacts added successfully to group: {}", groupId);
        return mapGroupToResponse(group);
    }

    /**
     * Remove contact from group
     */
    public void removeContactFromGroup(Long userId, Long groupId, Long contactId) {
        log.info("Removing contact: {} from group: {} for user: {}", contactId, groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        groupContactRepository.deleteByIdGroupIdAndIdContactId(groupId, contactId);

        log.info("Contact removed successfully from group: {}", groupId);
    }

    /**
     * Get group members
     */
    @Transactional(readOnly = true)
    public GroupResponse getGroupMembers(Long userId, Long groupId) {
        log.info("Fetching members of group: {} for user: {}", groupId, userId);

        ContactGroup group = groupRepository.findByIdAndUserId(groupId, userId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        return mapGroupToResponse(group);
    }

    /**
     * Map ContactGroup to GroupResponse with member details
     */
    private GroupResponse mapGroupToResponse(ContactGroup group) {
        List<GroupContact> members = groupContactRepository.findByIdGroupId(group.getId());
        List<Long> memberIds = members.stream()
                .map(gc -> gc.getId().getContactId())
                .collect(Collectors.toList());

        return GroupResponse.builder()
                .id(group.getId())
                .userId(group.getUserId())
                .groupName(group.getGroupName())
                .description(group.getDescription())
                .memberCount(memberIds.size())
                .memberIds(memberIds)
                .createdAt(group.getCreatedAt().format(dateTimeFormatter))
                .updatedAt(group.getUpdatedAt().format(dateTimeFormatter))
                .build();
    }
}

