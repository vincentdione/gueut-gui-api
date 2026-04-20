package com.gueut.application.usecases.listing;

import com.gueut.application.ports.out.ListingRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.marketplace.aggregate.Listing;

/**
 * Cas d'usage : Publier une annonce
 */
public class PublishListingUseCase {
    private final ListingRepository listingRepository;
    private final SecurityProvider securityProvider;

    public PublishListingUseCase(ListingRepository listingRepository, SecurityProvider securityProvider) {
        this.listingRepository = listingRepository;
        this.securityProvider = securityProvider;
    }

    public Listing execute(PublishListingCommand command) {
        String tenantId = securityProvider.getCurrentTenantId();
        String breederId = securityProvider.getCurrentUserId();

        Listing listing = listingRepository.findById(command.listingId(), tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Listing not found"));

        // Vérifier que l'éleveur est le propriétaire
        if (!listing.getBreederId().equals(breederId)) {
            throw new IllegalArgumentException("You don't own this listing");
        }

        listing.publish();
        return listingRepository.save(listing);
    }
}
