package com.scm.group.controller;

import com.scm.group.dto.AddContactsRequest;
import com.scm.group.dto.CreateGroupRequest;
import com.scm.group.dto.GroupResponse;
import com.scm.group.service.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Groups", description = "Group management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class GroupController {

    private final GroupService groupService;

    /**
     * Create a new group
     */
    @PostMapping
    @Operation(summary = "Create group", description = "Create a new contact group")
    public ResponseEntity<GroupResponse> createGroup(
            Authentication authentication,
            @Valid @RequestBody CreateGroupRequest request) {
        log.info("Creating group for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        GroupResponse response = groupService.createGroup(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all groups
     */
    @GetMapping
    @Operation(summary = "Get all groups", description = "Retrieve paginated list of groups")
    public ResponseEntity<Page<GroupResponse>> getAllGroups(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all groups for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size);
        Page<GroupResponse> response = groupService.getAllGroups(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get group by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get group by ID", description = "Retrieve a specific group by ID")
    public ResponseEntity<GroupResponse> getGroupById(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Fetching group: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        GroupResponse response = groupService.getGroupById(userId, id);
        return ResponseEntity.ok(response);
    }

    /**
     * Update group
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update group", description = "Update an existing group")
    public ResponseEntity<GroupResponse> updateGroup(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody CreateGroupRequest request) {
        log.info("Updating group: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        GroupResponse response = groupService.updateGroup(userId, id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete group
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete group", description = "Delete a group and its associations")
    public ResponseEntity<String> deleteGroup(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Deleting group: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        groupService.deleteGroup(userId, id);
        return ResponseEntity.ok("Group deleted successfully");
    }

    /**
     * Add contacts to group
     */
    @PostMapping("/{id}/contacts")
    @Operation(summary = "Add contacts to group", description = "Add multiple contacts to a group")
    public ResponseEntity<GroupResponse> addContactsToGroup(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody AddContactsRequest request) {
        log.info("Adding contacts to group: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        GroupResponse response = groupService.addContactsToGroup(userId, id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Get group members
     */
    @GetMapping("/{id}/contacts")
    @Operation(summary = "Get group members", description = "Retrieve all members of a group")
    public ResponseEntity<GroupResponse> getGroupMembers(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Fetching members of group: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        GroupResponse response = groupService.getGroupMembers(userId, id);
        return ResponseEntity.ok(response);
    }

    /**
     * Remove contact from group
     */
    @DeleteMapping("/{id}/contacts/{contactId}")
    @Operation(summary = "Remove contact from group", description = "Remove a contact from a group")
    public ResponseEntity<String> removeContactFromGroup(
            Authentication authentication,
            @PathVariable Long id,
            @PathVariable Long contactId) {
        log.info("Removing contact: {} from group: {} for user: {}", contactId, id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        groupService.removeContactFromGroup(userId, id, contactId);
        return ResponseEntity.ok("Contact removed from group");
    }

    private Long getUserIdFromToken(Authentication authentication) {
        return 1L;
    }
}

