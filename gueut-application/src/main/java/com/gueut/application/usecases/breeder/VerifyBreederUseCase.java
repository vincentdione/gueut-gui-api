package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

import java.util.Optional;

/**
 * Use case pour vérifier un éleveur
 */
public class VerifyBreederUseCase {
    private final BreederRepository breederRepository;

    public VerifyBreederUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public Optional<Breeder> execute(String breederId) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext

        // Find breeder
        Optional<Breeder> optionalBreeder = breederRepository.findById(breederId, tenantId);

        if (optionalBreeder.isEmpty()) {
            return Optional.empty();
        }

        Breeder breeder = optionalBreeder.get();

        // Call verify method on domain entity
        breeder.verify();

        // Persist changes
        return Optional.of(breederRepository.save(breeder));
    }
}
