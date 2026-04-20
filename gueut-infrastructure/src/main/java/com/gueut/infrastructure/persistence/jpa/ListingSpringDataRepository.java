package com.gueut.infrastructure.persistence.jpa;

import com.gueut.infrastructure.persistence.jpa.ListingJpaEntity.ListingStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository pour les annonces
 */
@Repository
public interface ListingSpringDataRepository extends JpaRepository<ListingJpaEntity, String> {
    Optional<ListingJpaEntity> findByIdAndTenantId(String id, String tenantId);

    List<ListingJpaEntity> findByBreederIdAndTenantId(String breederId, String tenantId);

    List<ListingJpaEntity> findByTenantId(String tenantId);

    List<ListingJpaEntity> findByTenantIdAndStatus(String tenantId, ListingStatusEnum status);

    void deleteByTenantId(String tenantId);
}
