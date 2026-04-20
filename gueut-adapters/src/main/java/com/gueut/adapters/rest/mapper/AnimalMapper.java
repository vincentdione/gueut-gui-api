package com.gueut.adapters.rest.mapper;

import com.gueut.adapters.rest.dto.AnimalResponseDto;
import com.gueut.adapters.rest.dto.CreateAnimalRequestDto;
import com.gueut.adapters.rest.dto.UpdateAnimalRequestDto;
import com.gueut.application.usecases.animal.CreateAnimalCommand;
import com.gueut.application.usecases.animal.UpdateAnimalCommand;
import com.gueut.domain.livestock.aggregate.Animal;
import com.gueut.domain.livestock.valueobjects.AnimalGender;
import com.gueut.domain.livestock.valueobjects.AnimalStatus;
import com.gueut.domain.livestock.valueobjects.AnimalType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper pour les DTOs Animal
 */
@Mapper(componentModel = "spring")
public interface AnimalMapper {
    CreateAnimalCommand toCreateCommand(CreateAnimalRequestDto dto);

    UpdateAnimalCommand toUpdateCommand(String animalId, UpdateAnimalRequestDto dto);

    @Mapping(target = "gender", expression = "java(animal.getGender().getValue())")
    @Mapping(target = "type", expression = "java(animal.getType().getValue())")
    @Mapping(target = "status", expression = "java(animal.getStatus().getValue())")
    @Mapping(target = "fatherId", source = "animal.pedigree.fatherId")
    @Mapping(target = "motherId", source = "animal.pedigree.motherId")
    AnimalResponseDto toResponseDto(Animal animal);
}
