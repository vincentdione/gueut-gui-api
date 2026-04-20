package com.gueut.adapters.rest.dto;

import lombok.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAnimalRequestDto {
    @NotBlank(message = "Animal name is required")
    private String name;

    @NotBlank(message = "Gender is required")
    private String gender;

    private String color;

    private String breed;

    @NotBlank(message = "Animal type is required")
    private String type;

    @NotNull(message = "Birth date is required")
    private String birthDate;

    private String fatherId;

    private String motherId;
}
