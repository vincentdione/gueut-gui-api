package com.gueut.application.ports.out;

import com.gueut.domain.breeder.aggregate.Breeder;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie : Persistence pour les éleveurs
 * Implémenté par la couche infrastructure
 */
public interface BreederRepository {
    Breeder save(Breeder breeder);

    Optional<Breeder> findById(String id, String tenantId);

    Optional<Breeder> findByKeycloakId(String keycloakId, String tenantId);

    Optional<Breeder> findByEmail(String email, String tenantId);

    List<Breeder> findByTenantId(String tenantId);

    List<Breeder> findVerified(String tenantId);

    void delete(String id, String tenantId);

    void deleteAll(String tenantId);
}
