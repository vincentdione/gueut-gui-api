package com.gueut.application.usecases.breeder;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;

import java.util.List;

/**
 * Use case pour lister les éleveurs d'un locataire
 */
public class ListBreedersUseCase {
    private final BreederRepository breederRepository;

    public ListBreedersUseCase(BreederRepository breederRepository) {
        this.breederRepository = breederRepository;
    }

    public List<Breeder> execute() {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext
        return breederRepository.findByTenantId(tenantId);
    }
}
