package com.gueut.domain.breeder.aggregate;

import com.gueut.domain.shared.Entity;
import com.gueut.domain.shared.IdGenerator;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Agrégat racine: Breeder
 * Représente un éleveur/tenant dans le système
 */
@Getter
public class Breeder extends Entity {
    private final String tenantId;
    private final String keycloakId;
    private final String email;
    private String name;
    private String location;
    private String registrationNumber;
    private BreederStatus status;
    private boolean verified;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public enum BreederStatus {
        ACTIVE,
        SUSPENDED,
        DELETED
    }

    @Builder
    public Breeder(
            String id,
            String tenantId,
            String keycloakId,
            String email,
            String name,
            String location,
            String registrationNumber,
            BreederStatus status,
            boolean verified,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        super(id != null ? id : IdGenerator.generateId());

        // Validation métier
        if (tenantId == null || tenantId.isBlank()) {
            throw new IllegalArgumentException("Tenant ID is required");
        }
        if (keycloakId == null || keycloakId.isBlank()) {
            throw new IllegalArgumentException("Keycloak ID is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Breeder name is required");
        }

        this.tenantId = tenantId;
        this.keycloakId = keycloakId;
        this.email = email;
        this.name = name;
        this.location = location;
        this.registrationNumber = registrationNumber;
        this.status = status != null ? status : BreederStatus.ACTIVE;
        this.verified = verified;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.updatedAt = updatedAt != null ? updatedAt : LocalDateTime.now();
    }

    /**
     * Méthodes métier
     */

    public void verify() {
        this.verified = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void unverify() {
        this.verified = false;
        this.updatedAt = LocalDateTime.now();
    }

    public void suspend() {
        if (this.status == BreederStatus.DELETED) {
            throw new IllegalStateException("Cannot suspend a deleted breeder");
        }
        this.status = BreederStatus.SUSPENDED;
        this.updatedAt = LocalDateTime.now();
    }

    public void reactivate() {
        if (this.status == BreederStatus.DELETED) {
            throw new IllegalStateException("Cannot reactivate a deleted breeder");
        }
        this.status = BreederStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void delete() {
        this.status = BreederStatus.DELETED;
        this.verified = false;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canPublishListings() {
        return this.status == BreederStatus.ACTIVE && this.verified;
    }

    public boolean isActive() {
        return this.status == BreederStatus.ACTIVE;
    }
}
