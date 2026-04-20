package com.gueut.adapters.rest.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO pour la réponse d'un éleveur
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BreederResponseDto {
    private String id;
    private String email;
    private String name;
    private String location;
    private String registrationNumber;
    private String status;
    private boolean verified;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
