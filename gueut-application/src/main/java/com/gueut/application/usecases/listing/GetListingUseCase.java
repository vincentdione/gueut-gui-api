package com.gueut.application.usecases.listing;

import com.gueut.application.ports.out.ListingRepository;
import com.gueut.domain.marketplace.aggregate.Listing;

import java.util.Optional;

/**
 * Use case pour obtenir une annonce par son ID
 */
public class GetListingUseCase {
    private final ListingRepository listingRepository;

    public GetListingUseCase(ListingRepository listingRepository) {
        this.listingRepository = listingRepository;
    }

    public Optional<Listing> execute(String listingId) {
        // Get tenant from security context
        String tenantId = "default-tenant"; // TODO: Extract from SecurityContext
        return listingRepository.findById(listingId, tenantId);
    }
}
