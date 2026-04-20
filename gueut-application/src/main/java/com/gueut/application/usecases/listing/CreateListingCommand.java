package com.gueut.application.usecases.listing;

import java.math.BigDecimal;

/**
 * DTO : Créer une annonce
 */
public record CreateListingCommand(
        String animalId,
        String title,
        String description,
        BigDecimal price
) {}
