package com.gueut.application.usecases.animal;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.livestock.aggregate.Animal;
import com.gueut.domain.livestock.valueobjects.*;

import java.time.LocalDateTime;

/**
 * Cas d'usage : Créer un nouvel animal
 */
public class CreateAnimalUseCase {
    private final AnimalRepository animalRepository;
    private final SecurityProvider securityProvider;

    public CreateAnimalUseCase(AnimalRepository animalRepository, SecurityProvider securityProvider) {
        this.animalRepository = animalRepository;
        this.securityProvider = securityProvider;
    }

    public Animal execute(CreateAnimalCommand command) {
        String tenantId = securityProvider.getCurrentTenantId();
        String ownerId = securityProvider.getCurrentUserId();

        // Créer l'animal
        Animal animal = Animal.builder()
                .tenantId(tenantId)
                .ownerId(ownerId)
                .name(command.name())
                .gender(AnimalGender.of(command.gender()))
                .color(command.color())
                .breed(command.breed())
                .type(AnimalType.of(command.type()))
                .birthDate(LocalDateTime.parse(command.birthDate()))
                .pedigree(new Pedigree(command.fatherId(), command.motherId()))
                .build();

        // Persister
        return animalRepository.save(animal);
    }
}
