package com.gueut.adapters.rest.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnimalResponseDto {
    private String id;
    private String name;
    private String gender;
    private String color;
    private String breed;
    private String type;
    private LocalDateTime birthDate;
    private String status;
    private String fatherId;
    private String motherId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
