package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;

/**
 * Use case pour supprimer un éleveur
 */
public class DeleteBreederUseCase {
    private final BreederRepository breederRepository;

    public DeleteBreederUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public void execute(String breederId) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext

        // Verify breeder exists and belongs to tenant before deletion
        breederRepository.findById(breederId, tenantId).ifPresent(breeder -> {
            breederRepository.delete(breederId, tenantId);
        });
    }
}
