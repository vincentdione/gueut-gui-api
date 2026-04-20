package com.gueut.application.usecases.animal;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.livestock.aggregate.Animal;

/**
 * Cas d'usage : Mettre à jour les informations d'un animal
 */
public class UpdateAnimalUseCase {
    private final AnimalRepository animalRepository;
    private final SecurityProvider securityProvider;

    public UpdateAnimalUseCase(AnimalRepository animalRepository, SecurityProvider securityProvider) {
        this.animalRepository = animalRepository;
        this.securityProvider = securityProvider;
    }

    public Animal execute(UpdateAnimalCommand command) {
        String tenantId = securityProvider.getCurrentTenantId();
        
        Animal animal = animalRepository.findById(command.animalId(), tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        // Mettre à jour les informations
        if (command.name() != null && !command.name().isBlank()) {
            animal.renameAnimal(command.name());
        }
        if (command.color() != null && !command.color().isBlank()) {
            animal.updateColor(command.color());
        }

        return animalRepository.save(animal);
    }
}
