package com.gueut.application.usecases.animal;

/**
 * DTO : Mettre à jour un animal
 */
public record UpdateAnimalCommand(
        String animalId,
        String name,
        String color
) {}
