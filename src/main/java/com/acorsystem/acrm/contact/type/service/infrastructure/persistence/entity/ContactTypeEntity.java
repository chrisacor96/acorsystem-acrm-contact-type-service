package com.acorsystem.acrm.contact.type.service.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "acrm_contact_types")
public class ContactTypeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cotyv_name", length = 100, nullable = false)
    private String name;

    @Column(name = "cotyv_DESCRIPTION", length = 200)
    private String description;

    @Column(name = "cotyv_CREATED_USER", length = 100, nullable = false)
    private String createdUser;

    @Column(name = "cotyd_CREATED_DATE", nullable = false)
    private LocalDateTime createdDate;

    @Column(name = "cotyv_UPDATED_USER", length = 100)
    private String updatedUser;

    @Column(name = "cotyd_UPDATED_DATE")
    private LocalDateTime updatedDate;

    @Column(name = "cotyb_STATUS", nullable = false)
    private Boolean status;

}
