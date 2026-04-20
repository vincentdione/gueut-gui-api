package com.gueut.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO pour la création d'une annonce
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateListingRequestDto {
    @NotBlank(message = "Animal ID is required")
    private String animalId;

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200, message = "Title must be between 5 and 200 characters")
    private String title;

    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    private String description;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    private BigDecimal price;

    @NotBlank(message = "Listing status is required")
    private String status;
}
