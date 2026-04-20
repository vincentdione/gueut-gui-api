package com.gueut.infrastructure.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository pour les éleveurs
 */
@Repository
public interface BreederSpringDataRepository extends JpaRepository<BreederJpaEntity, String> {
    Optional<BreederJpaEntity> findByIdAndTenantId(String id, String tenantId);

    Optional<BreederJpaEntity> findByKeycloakIdAndTenantId(String keycloakId, String tenantId);

    Optional<BreederJpaEntity> findByEmailAndTenantId(String email, String tenantId);

    List<BreederJpaEntity> findByTenantId(String tenantId);

    List<BreederJpaEntity> findByTenantIdAndVerifiedIsTrue(String tenantId);

    void deleteByTenantId(String tenantId);
}
