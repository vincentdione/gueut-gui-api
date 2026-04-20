package com.gueut.application.usecases.animal;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.livestock.aggregate.Animal;

import java.util.List;

/**
 * Cas d'usage : Lister tous les animaux du tenant
 */
public class ListAnimalsByTenantUseCase {
    private final AnimalRepository animalRepository;
    private final SecurityProvider securityProvider;

    public ListAnimalsByTenantUseCase(AnimalRepository animalRepository, SecurityProvider securityProvider) {
        this.animalRepository = animalRepository;
        this.securityProvider = securityProvider;
    }

    public List<Animal> execute() {
        String tenantId = securityProvider.getCurrentTenantId();
        return animalRepository.findByTenantId(tenantId);
    }
}
