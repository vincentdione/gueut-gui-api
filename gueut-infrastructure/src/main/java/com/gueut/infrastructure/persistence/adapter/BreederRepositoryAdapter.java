package com.gueut.infrastructure.persistence.adapter;

import com.gueut.application.ports.out.BreederRepository;
import com.gueut.domain.breeder.aggregate.Breeder;
import com.gueut.infrastructure.persistence.jpa.BreederJpaEntity;
import com.gueut.infrastructure.persistence.jpa.BreederSpringDataRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptateur : implémentation du port BreederRepository
 */
@Component
public class BreederRepositoryAdapter implements BreederRepository {
    private final BreederSpringDataRepository repository;

    public BreederRepositoryAdapter(BreederSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Breeder save(Breeder breeder) {
        BreederJpaEntity entity = BreederJpaEntity.fromDomain(breeder);
        BreederJpaEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Breeder> findById(String id, String tenantId) {
        return repository.findByIdAndTenantId(id, tenantId)
                .map(BreederJpaEntity::toDomain);
    }

    @Override
    public Optional<Breeder> findByKeycloakId(String keycloakId, String tenantId) {
        return repository.findByKeycloakIdAndTenantId(keycloakId, tenantId)
                .map(BreederJpaEntity::toDomain);
    }

    @Override
    public Optional<Breeder> findByEmail(String email, String tenantId) {
        return repository.findByEmailAndTenantId(email, tenantId)
                .map(BreederJpaEntity::toDomain);
    }

    @Override
    public List<Breeder> findByTenantId(String tenantId) {
        return repository.findByTenantId(tenantId).stream()
                .map(BreederJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Breeder> findVerified(String tenantId) {
        return repository.findByTenantIdAndVerifiedIsTrue(tenantId).stream()
                .map(BreederJpaEntity::toDomain)
                .toList();
    }

    @Override
    public void delete(String id, String tenantId) {
        repository.findByIdAndTenantId(id, tenantId).ifPresent(repository::delete);
    }

    @Override
    public void deleteAll(String tenantId) {
        repository.deleteByTenantId(tenantId);
    }
}
