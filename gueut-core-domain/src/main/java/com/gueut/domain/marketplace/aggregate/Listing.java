package com.gueut.domain.marketplace.aggregate;

import com.gueut.domain.shared.Entity;
import com.gueut.domain.shared.IdGenerator;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Agrégat racine: Listing
 * Représente une annonce de vente d'animal sur la marketplace
 */
@Getter
public class Listing extends Entity {
    private final String tenantId;
    private final String breederId;
    private final String animalId;
    private final String title;
    private final String description;
    private final BigDecimal price;
    private ListingStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime publishedAt;
    private LocalDateTime soldAt;
    private LocalDateTime updatedAt;

    public enum ListingStatus {
        DRAFT,
        ACTIVE,
        SOLD,
        CANCELLED
    }

    @Builder
    public Listing(
            String id,
            String tenantId,
            String breederId,
            String animalId,
            String title,
            String description,
            BigDecimal price,
            ListingStatus status,
            LocalDateTime createdAt,
            LocalDateTime publishedAt,
            LocalDateTime soldAt,
            LocalDateTime updatedAt
    ) {
        super(id != null ? id : IdGenerator.generateId());

        // Validation métier
        if (tenantId == null || tenantId.isBlank()) {
            throw new IllegalArgumentException("Tenant ID is required");
        }
        if (breederId == null || breederId.isBlank()) {
            throw new IllegalArgumentException("Breeder ID is required");
        }
        if (animalId == null || animalId.isBlank()) {
            throw new IllegalArgumentException("Animal ID is required");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Listing title is required");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Listing price must be greater than 0");
        }

        this.tenantId = tenantId;
        this.breederId = breederId;
        this.animalId = animalId;
        this.title = title;
        this.description = description;
        this.price = price;
        this.status = status != null ? status : ListingStatus.DRAFT;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.publishedAt = publishedAt;
        this.soldAt = soldAt;
        this.updatedAt = updatedAt != null ? updatedAt : LocalDateTime.now();
    }

    /**
     * Méthodes métier
     */

    public void publish() {
        if (this.status != ListingStatus.DRAFT) {
            throw new IllegalStateException("Only draft listings can be published");
        }
        this.status = ListingStatus.ACTIVE;
        this.publishedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsSold() {
        if (this.status != ListingStatus.ACTIVE) {
            throw new IllegalStateException("Only active listings can be marked as sold");
        }
        this.status = ListingStatus.SOLD;
        this.soldAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == ListingStatus.SOLD) {
            throw new IllegalStateException("Cannot cancel a sold listing");
        }
        this.status = ListingStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canBePublished() {
        return this.status == ListingStatus.DRAFT;
    }

    public boolean isActive() {
        return this.status == ListingStatus.ACTIVE;
    }
}
