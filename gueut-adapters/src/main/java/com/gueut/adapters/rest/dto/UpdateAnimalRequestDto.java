package com.gueut.adapters.rest.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateAnimalRequestDto {
    private String name;
    private String color;
}
