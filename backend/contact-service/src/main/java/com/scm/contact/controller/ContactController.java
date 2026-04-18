package com.scm.contact.controller;

import com.scm.contact.dto.ContactResponse;
import com.scm.contact.dto.CreateContactRequest;
import com.scm.contact.service.ContactService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contacts")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Contacts", description = "Contact management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class ContactController {

    private final ContactService contactService;

    /**
     * Create a new contact
     */
    @PostMapping
    @Operation(summary = "Create contact", description = "Create a new contact for the authenticated user")
    public ResponseEntity<ContactResponse> createContact(
            Authentication authentication,
            @Valid @RequestBody CreateContactRequest request) {
        log.info("Creating contact for user: {}", authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        ContactResponse response = contactService.createContact(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all contacts (paginated)
     */
    @GetMapping
    @Operation(summary = "Get all contacts", description = "Retrieve paginated list of contacts")
    public ResponseEntity<Page<ContactResponse>> getAllContacts(
            Authentication authentication,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction) {
        log.info("Fetching all contacts for user: {} (page: {}, size: {})", authentication.getName(), page, size);
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sortBy));
        Page<ContactResponse> response = contactService.getAllContacts(userId, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Get contact by ID
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get contact by ID", description = "Retrieve a specific contact by ID")
    public ResponseEntity<ContactResponse> getContactById(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Fetching contact: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        ContactResponse response = contactService.getContactById(userId, id);
        return ResponseEntity.ok(response);
    }

    /**
     * Search contacts
     */
    @GetMapping("/search")
    @Operation(summary = "Search contacts", description = "Search contacts by name, email or phone")
    public ResponseEntity<Page<ContactResponse>> searchContacts(
            Authentication authentication,
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Searching contacts for user: {} with query: {}", authentication.getName(), query);
        Long userId = getUserIdFromToken(authentication);
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<ContactResponse> response = contactService.searchContacts(userId, query, pageable);
        return ResponseEntity.ok(response);
    }

    /**
     * Update contact
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update contact", description = "Update an existing contact")
    public ResponseEntity<ContactResponse> updateContact(
            Authentication authentication,
            @PathVariable Long id,
            @Valid @RequestBody CreateContactRequest request) {
        log.info("Updating contact: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        ContactResponse response = contactService.updateContact(userId, id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete contact
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete contact", description = "Soft delete a contact")
    public ResponseEntity<String> deleteContact(
            Authentication authentication,
            @PathVariable Long id) {
        log.info("Deleting contact: {} for user: {}", id, authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        contactService.deleteContact(userId, id);
        return ResponseEntity.ok("Contact deleted successfully");
    }

    /**
     * Bulk delete contacts
     */
    @PostMapping("/bulk-delete")
    @Operation(summary = "Bulk delete contacts", description = "Delete multiple contacts at once")
    public ResponseEntity<String> bulkDeleteContacts(
            Authentication authentication,
            @RequestBody List<Long> contactIds) {
        log.info("Bulk deleting {} contacts for user: {}", contactIds.size(), authentication.getName());
        Long userId = getUserIdFromToken(authentication);
        contactService.bulkDeleteContacts(userId, contactIds);
        return ResponseEntity.ok("Contacts deleted successfully");
    }

    private Long getUserIdFromToken(Authentication authentication) {
        // In a real scenario, extract from JWT token
        // For now, using a placeholder - will be enhanced with actual token parsing
        return 1L;
    }
}

