package com.scm.group.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "group_contacts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupContact {

    @EmbeddedId
    private GroupContactId id;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GroupContactId implements Serializable {
        @Column(name = "group_id")
        private Long groupId;

        @Column(name = "contact_id")
        private Long contactId;
    }
}

