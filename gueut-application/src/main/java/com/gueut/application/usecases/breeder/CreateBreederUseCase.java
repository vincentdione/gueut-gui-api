package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;
import java.time.LocalDateTime;

/**
 * Use case pour créer un éleveur
 */
public class CreateBreederUseCase {
    private final BreederRepository breederRepository;

    public CreateBreederUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public Breeder execute(CreateBreederCommand command) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext

        // Create breeder domain entity using builder
        Breeder breeder = Breeder.builder()
                .tenantId(tenantId)
                .keycloakId(command.getKeycloakId())
                .email(command.getEmail())
                .name(command.getName())
                .location(command.getAddress())
                .registrationNumber(command.getSpecialization())
                .status(Breeder.BreederStatus.ACTIVE)
                .verified(false)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Persist using repository
        return breederRepository.save(breeder);
    }
}

