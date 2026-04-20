package com.gueut.domain.livestock.valueobjects;

import com.gueut.domain.shared.ValueObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Value Object représentant le sexe d'un animal
 */
@Getter
@EqualsAndHashCode(callSuper = true)
public class AnimalGender extends ValueObject {
    private final String value;

    public static final AnimalGender MALE = new AnimalGender("MALE");
    public static final AnimalGender FEMALE = new AnimalGender("FEMALE");
    public static final AnimalGender UNKNOWN = new AnimalGender("UNKNOWN");

    private AnimalGender(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Animal gender cannot be null or empty");
        }
        this.value = value;
    }

    public static AnimalGender of(String value) {
        return switch (value.toUpperCase()) {
            case "MALE" -> MALE;
            case "FEMALE" -> FEMALE;
            case "UNKNOWN" -> UNKNOWN;
            default -> throw new IllegalArgumentException("Unknown gender: " + value);
        };
    }
}
