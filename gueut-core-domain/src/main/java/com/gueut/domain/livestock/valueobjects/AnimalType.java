package com.gueut.domain.livestock.valueobjects;

import com.gueut.domain.shared.ValueObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Value Object représentant le type d'animal
 */
@Getter
@EqualsAndHashCode(callSuper = true)
public class AnimalType extends ValueObject {
    private final String value;

    public static final AnimalType SHEEP = new AnimalType("SHEEP");
    public static final AnimalType DOG = new AnimalType("DOG");
    public static final AnimalType GOAT = new AnimalType("GOAT");
    public static final AnimalType CATTLE = new AnimalType("CATTLE");

    private AnimalType(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Animal type cannot be null or empty");
        }
        this.value = value;
    }

    public static AnimalType of(String value) {
        return switch (value.toUpperCase()) {
            case "SHEEP" -> SHEEP;
            case "DOG" -> DOG;
            case "GOAT" -> GOAT;
            case "CATTLE" -> CATTLE;
            default -> throw new IllegalArgumentException("Unknown animal type: " + value);
        };
    }
}
