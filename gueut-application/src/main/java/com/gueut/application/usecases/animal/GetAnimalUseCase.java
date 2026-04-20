package com.gueut.application.usecases.animal;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.livestock.aggregate.Animal;

import java.util.Optional;

/**
 * Cas d'usage : Récupérer un animal par ID
 */
public class GetAnimalUseCase {
    private final AnimalRepository animalRepository;
    private final SecurityProvider securityProvider;

    public GetAnimalUseCase(AnimalRepository animalRepository, SecurityProvider securityProvider) {
        this.animalRepository = animalRepository;
        this.securityProvider = securityProvider;
    }

    public Optional<Animal> execute(String animalId) {
        String tenantId = securityProvider.getCurrentTenantId();
        return animalRepository.findById(animalId, tenantId);
    }
}
