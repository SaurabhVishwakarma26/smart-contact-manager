package com.scm.user.controller;

import com.scm.user.dto.UserProfileResponse;
import com.scm.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "User Profile", description = "User profile management endpoints")
@SecurityRequirement(name = "Bearer Authentication")
public class UserController {

    private final UserService userService;

    /**
     * Get user profile
     */
    @GetMapping("/profile")
    @Operation(summary = "Get user profile", description = "Retrieve current authenticated user profile")
    public ResponseEntity<UserProfileResponse> getProfile(Authentication authentication) {
        log.info("Fetching profile for user: {}", authentication.getName());
        UserProfileResponse profile = userService.getUserProfileByEmail(authentication.getName());
        return ResponseEntity.ok(profile);
    }

    /**
     * Get user profile by ID
     */
    @GetMapping("/{userId}")
    @Operation(summary = "Get user by ID", description = "Retrieve user profile by user ID")
    public ResponseEntity<UserProfileResponse> getUserById(@PathVariable Long userId) {
        log.info("Fetching user profile for ID: {}", userId);
        UserProfileResponse profile = userService.getUserProfile(userId);
        return ResponseEntity.ok(profile);
    }

    /**
     * Update user profile
     */
    @PutMapping("/profile")
    @Operation(summary = "Update user profile", description = "Update current user profile information")
    public ResponseEntity<UserProfileResponse> updateProfile(
            Authentication authentication,
            @RequestBody UserProfileResponse updateRequest) {
        log.info("Updating profile for user: {}", authentication.getName());
        String userEmail = authentication.getName();
        UserProfileResponse currentUser = userService.getUserProfileByEmail(userEmail);
        UserProfileResponse updatedProfile = userService.updateProfile(currentUser.getId(), updateRequest);
        return ResponseEntity.ok(updatedProfile);
    }

    /**
     * Deactivate account
     */
    @DeleteMapping("/account")
    @Operation(summary = "Deactivate account", description = "Deactivate current user account")
    public ResponseEntity<String> deactivateAccount(Authentication authentication) {
        log.info("Deactivating account for user: {}", authentication.getName());
        UserProfileResponse currentUser = userService.getUserProfileByEmail(authentication.getName());
        userService.deactivateAccount(currentUser.getId());
        return ResponseEntity.ok("Account deactivated successfully");
    }
}

