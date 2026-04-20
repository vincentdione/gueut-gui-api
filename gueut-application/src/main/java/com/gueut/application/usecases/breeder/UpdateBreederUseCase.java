package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Use case pour mettre à jour un éleveur
 */
public class UpdateBreederUseCase {
    private final BreederRepository breederRepository;

    public UpdateBreederUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public Optional<Breeder> execute(UpdateBreederCommand command) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext

        // Find existing breeder
        Optional<Breeder> optionalBreeder = breederRepository.findById(command.getBreederId(), tenantId);

        if (optionalBreeder.isEmpty()) {
            return Optional.empty();
        }

        Breeder breeder = optionalBreeder.get();

        // Update mutable fields using reflection or directly if possible
        try {
            java.lang.reflect.Field nameField = Breeder.class.getDeclaredField("name");
            nameField.setAccessible(true);
            nameField.set(breeder, command.getName());

            java.lang.reflect.Field locationField = Breeder.class.getDeclaredField("location");
            locationField.setAccessible(true);
            locationField.set(breeder, command.getAddress());

            java.lang.reflect.Field regField = Breeder.class.getDeclaredField("registrationNumber");
            regField.setAccessible(true);
            regField.set(breeder, command.getSpecialization());

            java.lang.reflect.Field updatedAtField = Breeder.class.getDeclaredField("updatedAt");
            updatedAtField.setAccessible(true);
            updatedAtField.set(breeder, LocalDateTime.now());
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Failed to update breeder", e);
        }

        // Persist using repository
        return Optional.of(breederRepository.save(breeder));
    }
}

