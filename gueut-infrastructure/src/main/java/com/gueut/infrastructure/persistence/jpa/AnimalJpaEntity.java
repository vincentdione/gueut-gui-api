package com.gueut.infrastructure.persistence.jpa;

import com.gueut.domain.livestock.aggregate.Animal;
import com.gueut.domain.livestock.valueobjects.*;
import lombok.*;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entité JPA pour la persistence de Animal
 */
@Entity
@Table(name = "animals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalJpaEntity {
    @Id
    private String id;

    @Column(nullable = false)
    private String tenantId;

    @Column(nullable = false)
    private String ownerId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AnimalGenderEnum gender;

    private String color;

    private String breed;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AnimalTypeEnum type;

    @Column(nullable = false)
    private LocalDateTime birthDate;

    private String fatherId;

    private String motherId;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private AnimalStatusEnum status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Enums pour JPA
    public enum AnimalGenderEnum {
        MALE, FEMALE, UNKNOWN
    }

    public enum AnimalTypeEnum {
        SHEEP, DOG, GOAT, CATTLE
    }

    public enum AnimalStatusEnum {
        ACTIVE, SOLD, FOR_SALE, DECEASED
    }

    /**
     * Convertir de JPA Entity vers Domain Entity
     */
    public Animal toDomain() {
        return Animal.builder()
                .id(this.id)
                .tenantId(this.tenantId)
                .ownerId(this.ownerId)
                .name(this.name)
                .gender(AnimalGender.of(this.gender.name()))
                .color(this.color)
                .breed(this.breed)
                .type(AnimalType.of(this.type.name()))
                .birthDate(this.birthDate)
                .pedigree(new Pedigree(this.fatherId, this.motherId))
                .status(AnimalStatus.of(this.status.name()))
                .createdAt(this.createdAt)
                .updatedAt(this.updatedAt)
                .build();
    }

    /**
     * Convertir de Domain Entity vers JPA Entity
     */
    public static AnimalJpaEntity fromDomain(Animal animal) {
        return AnimalJpaEntity.builder()
                .id(animal.getId())
                .tenantId(animal.getTenantId())
                .ownerId(animal.getOwnerId())
                .name(animal.getName())
                .gender(AnimalGenderEnum.valueOf(animal.getGender().getValue()))
                .color(animal.getColor())
                .breed(animal.getBreed())
                .type(AnimalTypeEnum.valueOf(animal.getType().getValue()))
                .birthDate(animal.getBirthDate())
                .fatherId(animal.getPedigree().getFatherId())
                .motherId(animal.getPedigree().getMotherId())
                .status(AnimalStatusEnum.valueOf(animal.getStatus().getValue()))
                .createdAt(animal.getCreatedAt())
                .updatedAt(animal.getUpdatedAt())
                .build();
    }
}
