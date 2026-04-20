package com.gueut.infrastructure.persistence.adapter;

import com.gueut.application.ports.out.ListingRepository;
import com.gueut.domain.marketplace.aggregate.Listing;
import com.gueut.infrastructure.persistence.jpa.ListingJpaEntity;
import com.gueut.infrastructure.persistence.jpa.ListingJpaEntity.ListingStatusEnum;
import com.gueut.infrastructure.persistence.jpa.ListingSpringDataRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Adaptateur : implémentation du port ListingRepository
 */
@Component
public class ListingRepositoryAdapter implements ListingRepository {
    private final ListingSpringDataRepository repository;

    public ListingRepositoryAdapter(ListingSpringDataRepository repository) {
        this.repository = repository;
    }

    @Override
    public Listing save(Listing listing) {
        ListingJpaEntity entity = ListingJpaEntity.fromDomain(listing);
        ListingJpaEntity saved = repository.save(entity);
        return saved.toDomain();
    }

    @Override
    public Optional<Listing> findById(String id, String tenantId) {
        return repository.findByIdAndTenantId(id, tenantId)
                .map(ListingJpaEntity::toDomain);
    }

    @Override
    public List<Listing> findByBreederId(String breederId, String tenantId) {
        return repository.findByBreederIdAndTenantId(breederId, tenantId).stream()
                .map(ListingJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Listing> findByTenantId(String tenantId) {
        return repository.findByTenantId(tenantId).stream()
                .map(ListingJpaEntity::toDomain)
                .toList();
    }

    @Override
    public List<Listing> findActive(String tenantId) {
        return repository.findByTenantIdAndStatus(tenantId, ListingStatusEnum.ACTIVE).stream()
                .map(ListingJpaEntity::toDomain)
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
