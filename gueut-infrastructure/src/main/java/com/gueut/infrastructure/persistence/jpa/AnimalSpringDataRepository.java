package com.gueut.infrastructure.persistence.jpa;

import com.gueut.infrastructure.persistence.jpa.AnimalJpaEntity.AnimalStatusEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA Repository pour les animaux
 */
@Repository
public interface AnimalSpringDataRepository extends JpaRepository<AnimalJpaEntity, String> {
    Optional<AnimalJpaEntity> findByIdAndTenantId(String id, String tenantId);

    List<AnimalJpaEntity> findByTenantId(String tenantId);

    List<AnimalJpaEntity> findByOwnerIdAndTenantId(String ownerId, String tenantId);

    void deleteByTenantId(String tenantId);
}
