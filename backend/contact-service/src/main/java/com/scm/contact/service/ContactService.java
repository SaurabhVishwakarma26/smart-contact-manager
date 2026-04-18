package com.scm.contact.service;

import com.scm.contact.dto.ContactResponse;
import com.scm.contact.dto.CreateContactRequest;
import com.scm.contact.entity.Contact;
import com.scm.contact.repository.ContactRepository;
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
public class ContactService {

    private final ContactRepository contactRepository;
    private final DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_DATE_TIME;

    /**
     * Create a new contact
     */
    public ContactResponse createContact(Long userId, CreateContactRequest request) {
        log.info("Creating contact for user: {}", userId);

        Contact contact = Contact.builder()
                .userId(userId)
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .mobileNumber(request.getMobileNumber())
                .gender(request.getGender() != null ? Contact.Gender.valueOf(request.getGender()) : null)
                .dateOfBirth(request.getDateOfBirth())
                .linkedinUrl(request.getLinkedinUrl())
                .instagramHandle(request.getInstagramHandle())
                .youtubeChannel(request.getYoutubeChannel())
                .notes(request.getNotes())
                .isDeleted(false)
                .build();

        Contact savedContact = contactRepository.save(contact);
        log.info("Contact created successfully: {}", savedContact.getId());

        return mapContactToResponse(savedContact);
    }

    /**
     * Get contact by ID
     */
    @Transactional(readOnly = true)
    public ContactResponse getContactById(Long userId, Long contactId) {
        log.info("Fetching contact: {} for user: {}", contactId, userId);

        Contact contact = contactRepository.findByIdAndUserIdAndIsDeletedFalse(contactId, userId)
                .orElseThrow(() -> {
                    log.warn("Contact not found: {}", contactId);
                    return new RuntimeException("Contact not found");
                });

        return mapContactToResponse(contact);
    }

    /**
     * Get all contacts for a user (paginated)
     */
    @Transactional(readOnly = true)
    public Page<ContactResponse> getAllContacts(Long userId, Pageable pageable) {
        log.info("Fetching all contacts for user: {} (page: {})", userId, pageable.getPageNumber());

        Page<Contact> contacts = contactRepository.findByUserIdAndIsDeletedFalse(userId, pageable);
        List<ContactResponse> responses = contacts.getContent()
                .stream()
                .map(this::mapContactToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, contacts.getTotalElements());
    }

    /**
     * Search contacts
     */
    @Transactional(readOnly = true)
    public Page<ContactResponse> searchContacts(Long userId, String query, Pageable pageable) {
        log.info("Searching contacts for user: {} with query: {}", userId, query);

        Page<Contact> contacts = contactRepository.searchContacts(userId, query, pageable);
        List<ContactResponse> responses = contacts.getContent()
                .stream()
                .map(this::mapContactToResponse)
                .collect(Collectors.toList());

        return new PageImpl<>(responses, pageable, contacts.getTotalElements());
    }

    /**
     * Update contact
     */
    public ContactResponse updateContact(Long userId, Long contactId, CreateContactRequest request) {
        log.info("Updating contact: {} for user: {}", contactId, userId);

        Contact contact = contactRepository.findByIdAndUserIdAndIsDeletedFalse(contactId, userId)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        contact.setFirstName(request.getFirstName());
        contact.setLastName(request.getLastName());
        contact.setEmail(request.getEmail());
        contact.setMobileNumber(request.getMobileNumber());
        contact.setGender(request.getGender() != null ? Contact.Gender.valueOf(request.getGender()) : null);
        contact.setDateOfBirth(request.getDateOfBirth());
        contact.setLinkedinUrl(request.getLinkedinUrl());
        contact.setInstagramHandle(request.getInstagramHandle());
        contact.setYoutubeChannel(request.getYoutubeChannel());
        contact.setNotes(request.getNotes());

        Contact updatedContact = contactRepository.save(contact);
        log.info("Contact updated successfully: {}", contactId);

        return mapContactToResponse(updatedContact);
    }

    /**
     * Delete contact (soft delete)
     */
    public void deleteContact(Long userId, Long contactId) {
        log.info("Deleting contact: {} for user: {}", contactId, userId);

        Contact contact = contactRepository.findByIdAndUserIdAndIsDeletedFalse(contactId, userId)
                .orElseThrow(() -> new RuntimeException("Contact not found"));

        contact.setIsDeleted(true);
        contactRepository.save(contact);

        log.info("Contact deleted successfully: {}", contactId);
    }

    /**
     * Bulk delete contacts
     */
    public void bulkDeleteContacts(Long userId, List<Long> contactIds) {
        log.info("Bulk deleting {} contacts for user: {}", contactIds.size(), userId);

        List<Contact> contacts = contactRepository.findByIdInAndUserIdAndIsDeletedFalse(contactIds, userId);
        contacts.forEach(contact -> contact.setIsDeleted(true));
        contactRepository.saveAll(contacts);

        log.info("Bulk delete completed for {} contacts", contacts.size());
    }

    /**
     * Map Contact entity to ContactResponse DTO
     */
    private ContactResponse mapContactToResponse(Contact contact) {
        return ContactResponse.builder()
                .id(contact.getId())
                .userId(contact.getUserId())
                .firstName(contact.getFirstName())
                .lastName(contact.getLastName())
                .email(contact.getEmail())
                .mobileNumber(contact.getMobileNumber())
                .gender(contact.getGender() != null ? contact.getGender().name() : null)
                .dateOfBirth(contact.getDateOfBirth())
                .linkedinUrl(contact.getLinkedinUrl())
                .instagramHandle(contact.getInstagramHandle())
                .youtubeChannel(contact.getYoutubeChannel())
                .notes(contact.getNotes())
                .createdAt(contact.getCreatedAt().format(dateTimeFormatter))
                .updatedAt(contact.getUpdatedAt().format(dateTimeFormatter))
                .build();
    }
}

