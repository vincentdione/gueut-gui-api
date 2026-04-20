package com.gueut.domain.livestock.aggregate;

import com.gueut.domain.livestock.valueobjects.*;
import com.gueut.domain.shared.Entity;
import com.gueut.domain.shared.IdGenerator;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Agrégat racine: Animal
 * Représente un animal d'élevage avec toutes ses propriétés et métadonnées
 */
@Getter
public class Animal extends Entity {
    private final String tenantId;
    private final String ownerId;
    private String name;
    private final AnimalGender gender;
    private String color;
    private String breed;
    private final AnimalType type;
    private final LocalDateTime birthDate;
    private final Pedigree pedigree;
    private AnimalStatus status;
    private final LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @Builder
    public Animal(
            String id,
            String tenantId,
            String ownerId,
            String name,
            AnimalGender gender,
            String color,
            String breed,
            AnimalType type,
            LocalDateTime birthDate,
            Pedigree pedigree,
            AnimalStatus status,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        super(id != null ? id : IdGenerator.generateId());

        // Validation métier
        if (tenantId == null || tenantId.isBlank()) {
            throw new IllegalArgumentException("Tenant ID is required");
        }
        if (ownerId == null || ownerId.isBlank()) {
            throw new IllegalArgumentException("Owner ID is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Animal name is required");
        }
        if (gender == null) {
            throw new IllegalArgumentException("Animal gender is required");
        }
        if (type == null) {
            throw new IllegalArgumentException("Animal type is required");
        }
        if (birthDate == null) {
            throw new IllegalArgumentException("Birth date is required");
        }
        if (birthDate.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Birth date cannot be in the future");
        }

        this.tenantId = tenantId;
        this.ownerId = ownerId;
        this.name = name;
        this.gender = gender;
        this.color = color;
        this.breed = breed;
        this.type = type;
        this.birthDate = birthDate;
        this.pedigree = pedigree;
        this.status = status != null ? status : AnimalStatus.ACTIVE;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.updatedAt = updatedAt != null ? updatedAt : LocalDateTime.now();
    }

    /**
     * Methodes métier
     */

    public void renameAnimal(String newName) {
        if (newName == null || newName.isBlank()) {
            throw new IllegalArgumentException("Animal name cannot be null or empty");
        }
        this.name = newName;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateColor(String newColor) {
        this.color = newColor;
        this.updatedAt = LocalDateTime.now();
    }

    public void putForSale() {
        if (this.status == AnimalStatus.SOLD || this.status == AnimalStatus.DECEASED) {
            throw new IllegalStateException("Cannot put a sold or deceased animal for sale");
        }
        this.status = AnimalStatus.FOR_SALE;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsSold() {
        if (this.status != AnimalStatus.FOR_SALE) {
            throw new IllegalStateException("Only animals for sale can be marked as sold");
        }
        this.status = AnimalStatus.SOLD;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsActive() {
        this.status = AnimalStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsDeceased() {
        this.status = AnimalStatus.DECEASED;
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isAvailableForSale() {
        return this.status == AnimalStatus.ACTIVE;
    }

    public boolean isAlive() {
        return this.status != AnimalStatus.DECEASED;
    }
}
