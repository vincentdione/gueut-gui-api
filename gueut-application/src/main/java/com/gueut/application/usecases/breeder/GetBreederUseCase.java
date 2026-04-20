package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

import java.util.Optional;

/**
 * Use case pour obtenir un éleveur par son ID
 */
public class GetBreederUseCase {
    private final BreederRepository breederRepository;

    public GetBreederUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public Optional<Breeder> execute(String breederId) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext
        return breederRepository.findById(breederId, tenantId);
    }
}
