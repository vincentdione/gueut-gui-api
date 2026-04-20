package com.gueut.application.usecases.listing;

import com.gueut.application.ports.out.ListingRepository;
import com.gueut.domain.marketplace.aggregate.Listing;

import java.util.List;

/**
 * Use case pour lister les annonces actives (pour la marketplace)
 */
public class ListActiveListingsUseCase {
    private final ListingRepository listingRepository;

    public ListActiveListingsUseCase(ListingRepository listingRepository) {
        this.listingRepository = listingRepository;
    }

    public List<Listing> execute() {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext
        return listingRepository.findActive(tenantId);
    }
}
