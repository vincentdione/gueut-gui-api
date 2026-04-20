package com.gueut.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO pour la réponse d'une annonce
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ListingResponseDto {
    private String id;
    private String breederId;
    private String animalId;
    private String title;
    private String description;
    private BigDecimal price;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime publishedAt;
    private LocalDateTime updatedAt;
}
