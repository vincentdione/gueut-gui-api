package com.gueut.application.usecases.animal;

/**
 * DTO : Créer un animal
 */
public record CreateAnimalCommand(
        String name,
        String gender,
        String color,
        String breed,
        String type,
        String birthDate,
        String fatherId,
        String motherId
) {}
