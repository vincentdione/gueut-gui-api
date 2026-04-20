package com.gueut.domain.livestock.valueobjects;

import com.gueut.domain.shared.ValueObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Value Object représentant le statut d'un animal
 */
@Getter
@EqualsAndHashCode(callSuper = true)
public class AnimalStatus extends ValueObject {
    private final String value;

    public static final AnimalStatus ACTIVE = new AnimalStatus("ACTIVE");
    public static final AnimalStatus SOLD = new AnimalStatus("SOLD");
    public static final AnimalStatus FOR_SALE = new AnimalStatus("FOR_SALE");
    public static final AnimalStatus DECEASED = new AnimalStatus("DECEASED");

    private AnimalStatus(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Animal status cannot be null or empty");
        }
        this.value = value;
    }

    public static AnimalStatus of(String value) {
        return switch (value.toUpperCase()) {
            case "ACTIVE" -> ACTIVE;
            case "SOLD" -> SOLD;
            case "FOR_SALE" -> FOR_SALE;
            case "DECEASED" -> DECEASED;
            default -> throw new IllegalArgumentException("Unknown animal status: " + value);
        };
    }
}
