package com.gueut.infrastructure.persistence.jpa;

import com.gueut.domain.breeder.aggregate.Breeder;
import com.gueut.domain.breeder.aggregate.Breeder.BreederStatus;
import lombok.*;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entité JPA pour la persistence de Breeder
 */
@Entity
@Table(name = "breeders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BreederJpaEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String tenantId;

    @Column(nullable = false, unique = true)
    private String keycloakId;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String name;

    private String location;

    private String registrationNumber;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private BreederStatusEnum status;

    @Column(nullable = false)
    private boolean verified;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum BreederStatusEnum {
        ACTIVE, SUSPENDED, DELETED
    }

    /**
     * Convertir de JPA Entity vers Domain Entity
     */
    public Breeder toDomain() {
        return Breeder.builder()
                .id(this.id)
                .tenantId(this.tenantId)
                .keycloakId(this.keycloakId)
                .email(this.email)
                .name(this.name)
                .location(this.location)
                .registrationNumber(this.registrationNumber)
                .status(BreederStatus.valueOf(this.status.name()))
                .verified(this.verified)
                .createdAt(this.createdAt)
                .updatedAt(this.updatedAt)
                .build();
    }

    /**
     * Convertir de Domain Entity vers JPA Entity
     */
    public static BreederJpaEntity fromDomain(Breeder breeder) {
        return BreederJpaEntity.builder()
                .id(breeder.getId())
                .tenantId(breeder.getTenantId())
                .keycloakId(breeder.getKeycloakId())
                .email(breeder.getEmail())
                .name(breeder.getName())
                .location(breeder.getLocation())
                .registrationNumber(breeder.getRegistrationNumber())
                .status(BreederStatusEnum.valueOf(breeder.getStatus().name()))
                .verified(breeder.isVerified())
                .createdAt(breeder.getCreatedAt())
                .updatedAt(breeder.getUpdatedAt())
                .build();
    }
}
