package com.gueut.adapters.rest.controller;

import com.gueut.adapters.rest.dto.BreederResponseDto;
import com.gueut.adapters.rest.dto.CreateBreederRequestDto;
import com.gueut.adapters.rest.mapper.BreederMapper;
import com.gueut.application.usecases.breeder.*;
import com.gueut.domain.breeder.aggregate.Breeder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Contrôleur REST pour les éleveurs
 */
@RestController
@RequestMapping("/api/v1/breeders")
@RequiredArgsConstructor
public class BreederController {
    private final BreederMapper breederMapper;
    private final CreateBreederUseCase createBreederUseCase;
    private final GetBreederUseCase getBreederUseCase;
    private final ListBreedersUseCase listBreedersUseCase;
    private final UpdateBreederUseCase updateBreederUseCase;
    private final DeleteBreederUseCase deleteBreederUseCase;
    private final VerifyBreederUseCase verifyBreederUseCase;

    @PostMapping
    public ResponseEntity<BreederResponseDto> createBreeder(
            @Valid @RequestBody CreateBreederRequestDto request
    ) {
        CreateBreederCommand command = new CreateBreederCommand(
                request.getName(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getAddress(),
                request.getSpecialization(),
                "default-keycloak" // TODO: Extract from security context
        );

        Breeder breeder = createBreederUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(breederMapper.toResponseDto(breeder));
    }

    @GetMapping("/{breederId}")
    public ResponseEntity<BreederResponseDto> getBreeder(
            @PathVariable String breederId
    ) {
        return getBreederUseCase.execute(breederId)
                .map(breeder -> ResponseEntity.ok(breederMapper.toResponseDto(breeder)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<BreederResponseDto>> listBreeders() {
        List<Breeder> breeders = listBreedersUseCase.execute();
        List<BreederResponseDto> response = breeders.stream()
                .map(breederMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{breederId}")
    public ResponseEntity<BreederResponseDto> updateBreeder(
            @PathVariable String breederId,
            @Valid @RequestBody CreateBreederRequestDto request
    ) {
        UpdateBreederCommand command = new UpdateBreederCommand(
                breederId,
                request.getName(),
                request.getEmail(),
                request.getPhoneNumber(),
                request.getAddress(),
                request.getSpecialization()
        );

        return updateBreederUseCase.execute(command)
                .map(breeder -> ResponseEntity.ok(breederMapper.toResponseDto(breeder)))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{breederId}")
    public ResponseEntity<Void> deleteBreeder(
            @PathVariable String breederId
    ) {
        deleteBreederUseCase.execute(breederId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{breederId}/verify")
    public ResponseEntity<BreederResponseDto> verifyBreeder(
            @PathVariable String breederId
    ) {
        return verifyBreederUseCase.execute(breederId)
                .map(breeder -> ResponseEntity.ok(breederMapper.toResponseDto(breeder)))
                .orElse(ResponseEntity.notFound().build());
    }
}
