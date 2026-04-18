package com.scm.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileResponse {
    private Long id;
    private String email;
    private String username;
    private String phone;
    private String profilePictureUrl;
    private String role;
    private Boolean emailVerified;
    private String createdAt;
    private String lastLogin;
}

