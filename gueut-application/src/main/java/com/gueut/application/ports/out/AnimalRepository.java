package com.gueut.application.ports.out;

import com.gueut.domain.livestock.aggregate.Animal;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie : Persistence pour les animaux
 * Implémenté par la couche infrastructure
 */
public interface AnimalRepository {
    Animal save(Animal animal);

    Optional<Animal> findById(String id, String tenantId);

    List<Animal> findByTenantId(String tenantId);

    List<Animal> findByOwnerId(String ownerId, String tenantId);

    void delete(String id, String tenantId);

    void deleteAll(String tenantId);
}
