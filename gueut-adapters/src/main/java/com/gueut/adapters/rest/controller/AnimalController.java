package com.gueut.adapters.rest.controller;

import com.gueut.adapters.rest.dto.AnimalResponseDto;
import com.gueut.adapters.rest.dto.CreateAnimalRequestDto;
import com.gueut.adapters.rest.dto.UpdateAnimalRequestDto;
import com.gueut.adapters.rest.mapper.AnimalMapper;
import com.gueut.application.usecases.animal.*;
import com.gueut.domain.livestock.aggregate.Animal;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Contrôleur REST pour les animaux
 */
@RestController
@RequestMapping("/api/v1/animals")
@RequiredArgsConstructor
public class AnimalController {
    private final CreateAnimalUseCase createAnimalUseCase;
    private final GetAnimalUseCase getAnimalUseCase;
    private final ListAnimalsByTenantUseCase listAnimalsByTenantUseCase;
    private final UpdateAnimalUseCase updateAnimalUseCase;
    private final AnimalMapper animalMapper;

    @PostMapping
    public ResponseEntity<AnimalResponseDto> createAnimal(
            @Valid @RequestBody CreateAnimalRequestDto request
    ) {
        CreateAnimalCommand command = animalMapper.toCreateCommand(request);
        Animal animal = createAnimalUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(animalMapper.toResponseDto(animal));
    }

    @GetMapping("/{animalId}")
    public ResponseEntity<AnimalResponseDto> getAnimal(
            @PathVariable String animalId
    ) {
        Animal animal = getAnimalUseCase.execute(animalId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));
        return ResponseEntity.ok(animalMapper.toResponseDto(animal));
    }

    @GetMapping
    public ResponseEntity<List<AnimalResponseDto>> listAnimals() {
        List<Animal> animals = listAnimalsByTenantUseCase.execute();
        return ResponseEntity.ok(animals.stream()
                .map(animalMapper::toResponseDto)
                .toList());
    }

    @PutMapping("/{animalId}")
    public ResponseEntity<AnimalResponseDto> updateAnimal(
            @PathVariable String animalId,
            @Valid @RequestBody UpdateAnimalRequestDto request
    ) {
        UpdateAnimalCommand command = animalMapper.toUpdateCommand(animalId, request);
        Animal animal = updateAnimalUseCase.execute(command);
        return ResponseEntity.ok(animalMapper.toResponseDto(animal));
    }
}
