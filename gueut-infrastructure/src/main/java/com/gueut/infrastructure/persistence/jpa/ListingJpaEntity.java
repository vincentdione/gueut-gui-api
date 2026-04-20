package com.gueut.infrastructure.persistence.jpa;

import com.gueut.domain.marketplace.aggregate.Listing;
import com.gueut.domain.marketplace.aggregate.Listing.ListingStatus;
import lombok.*;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entité JPA pour la persistence de Listing
 */
@Entity
@Table(name = "listings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListingJpaEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String tenantId;

    @Column(nullable = false)
    private String breederId;

    @Column(nullable = false)
    private String animalId;

    @Column(nullable = false)
    private String title;

    @Lob
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ListingStatusEnum status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime publishedAt;

    private LocalDateTime soldAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public enum ListingStatusEnum {
        DRAFT, ACTIVE, SOLD, CANCELLED
    }

    /**
     * Convertir de JPA Entity vers Domain Entity
     */
    public Listing toDomain() {
        return Listing.builder()
                .id(this.id)
                .tenantId(this.tenantId)
                .breederId(this.breederId)
                .animalId(this.animalId)
                .title(this.title)
                .description(this.description)
                .price(this.price)
                .status(ListingStatus.valueOf(this.status.name()))
                .createdAt(this.createdAt)
                .publishedAt(this.publishedAt)
                .soldAt(this.soldAt)
                .updatedAt(this.updatedAt)
                .build();
    }

    /**
     * Convertir de Domain Entity vers JPA Entity
     */
    public static ListingJpaEntity fromDomain(Listing listing) {
        return ListingJpaEntity.builder()
                .id(listing.getId())
                .tenantId(listing.getTenantId())
                .breederId(listing.getBreederId())
                .animalId(listing.getAnimalId())
                .title(listing.getTitle())
                .description(listing.getDescription())
                .price(listing.getPrice())
                .status(ListingStatusEnum.valueOf(listing.getStatus().name()))
                .createdAt(listing.getCreatedAt())
                .publishedAt(listing.getPublishedAt())
                .soldAt(listing.getSoldAt())
                .updatedAt(listing.getUpdatedAt())
                .build();
    }
}
