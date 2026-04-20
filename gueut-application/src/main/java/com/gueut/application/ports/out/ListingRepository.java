package com.gueut.application.ports.out;

import com.gueut.domain.marketplace.aggregate.Listing;

import java.util.List;
import java.util.Optional;

/**
 * Port de sortie : Persistence pour les annonces
 * Implémenté par la couche infrastructure
 */
public interface ListingRepository {
    Listing save(Listing listing);

    Optional<Listing> findById(String id, String tenantId);

    List<Listing> findByBreederId(String breederId, String tenantId);

    List<Listing> findByTenantId(String tenantId);

    List<Listing> findActive(String tenantId);

    void delete(String id, String tenantId);

    void deleteAll(String tenantId);
}
