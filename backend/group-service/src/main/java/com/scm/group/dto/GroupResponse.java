package com.scm.group.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupResponse {
    private Long id;
    private Long userId;
    private String groupName;
    private String description;
    private Integer memberCount;
    private List<Long> memberIds;
    private String createdAt;
    private String updatedAt;
}

