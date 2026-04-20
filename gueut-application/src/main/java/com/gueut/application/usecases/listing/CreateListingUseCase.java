package com.gueut.application.usecases.listing;

import com.gueut.application.ports.out.AnimalRepository;
import com.gueut.application.ports.out.BreederRepository;
import com.gueut.application.ports.out.ListingRepository;
import com.gueut.application.ports.out.SecurityProvider;
import com.gueut.domain.marketplace.aggregate.Listing;

/**
 * Cas d'usage : Créer une nouvelle annonce
 */
public class CreateListingUseCase {
    private final ListingRepository listingRepository;
    private final AnimalRepository animalRepository;
    private final BreederRepository breederRepository;
    private final SecurityProvider securityProvider;

    public CreateListingUseCase(
            ListingRepository listingRepository,
            AnimalRepository animalRepository,
            BreederRepository breederRepository,
            SecurityProvider securityProvider
    ) {
        this.listingRepository = listingRepository;
        this.animalRepository = animalRepository;
        this.breederRepository = breederRepository;
        this.securityProvider = securityProvider;
    }

    public Listing execute(CreateListingCommand command) {
        String tenantId = securityProvider.getCurrentTenantId();
        String breederId = securityProvider.getCurrentUserId();

        // Vérifier que l'éleveur est vérifié
        var breeder = breederRepository.findById(breederId, tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Breeder not found"));

        if (!breeder.canPublishListings()) {
            throw new IllegalStateException("Breeder is not verified or not active");
        }

        // Vérifier que l'animal existe et appartient à l'éleveur
        var animal = animalRepository.findById(command.animalId(), tenantId)
                .orElseThrow(() -> new IllegalArgumentException("Animal not found"));

        if (!animal.getOwnerId().equals(breederId)) {
            throw new IllegalArgumentException("You don't own this animal");
        }

        // Créer l'annonce
        Listing listing = Listing.builder()
                .tenantId(tenantId)
                .breederId(breederId)
                .animalId(command.animalId())
                .title(command.title())
                .description(command.description())
                .price(command.price())
                .build();

        return listingRepository.save(listing);
    }
}
