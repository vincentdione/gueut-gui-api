package com.gueut.infrastructure.persistence.adapter;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.domain.livestock.aggregate.Animal;
import com.gueut.infrastructure.persistence.jpa.AnimalJpaEntity;
import com.gueut.infrastructure.persistence.jpa.AnimalSpringDataRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptateur : implémentation du port AnimalRepository
 */
@Component
public class AnimalRepositoryAdapter implements AnimalRepository {
    private final AnimalSpringDataRepository repository;

    public AnimalRepositoryAdapter(AnimalSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Animal save(Animal animal) {
        AnimalJpaEntity entity = AnimalJpaEntity.fromDomain(animal);
        AnimalJpaEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Animal> findById(String id, String tenantId) {
        return repository.findByIdAndTenantId(id, tenantId)
                .map(AnimalJpaEntity::toDomain);
    }

    @Override
    public List<Animal> findByTenantId(String tenantId) {
        return repository.findByTenantId(tenantId).stream()
                .map(AnimalJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Animal> findByOwnerId(String ownerId, String tenantId) {
        return repository.findByOwnerIdAndTenantId(ownerId, tenantId).stream()
                .map(AnimalJpaEntity::toDomain)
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
