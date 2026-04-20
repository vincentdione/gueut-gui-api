package com.gueut.adapters.rest.controller;

import com.gueut.adapters.rest.dto.CreateListingRequestDto;
import com.gueut.adapters.rest.dto.ListingResponseDto;
import com.gueut.adapters.rest.mapper.ListingMapper;
import com.gueut.application.usecases.listing.*;
import com.gueut.domain.marketplace.aggregate.Listing;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

/**
 * Contrôleur REST pour les annonces de vente
 */
@RestController
@RequestMapping("/api/v1/listings")
@RequiredArgsConstructor
public class ListingController {
    private final CreateListingUseCase createListingUseCase;
    private final GetListingUseCase getListingUseCase;
    private final ListActiveListingsUseCase listActiveListingsUseCase;
    private final PublishListingUseCase publishListingUseCase;
    private final ListingMapper listingMapper;

    @PostMapping
    public ResponseEntity<ListingResponseDto> createListing(
            @Valid @RequestBody CreateListingRequestDto request
    ) {
        CreateListingCommand command = listingMapper.toCreateCommand(request);
        Listing listing = createListingUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(listingMapper.toResponseDto(listing));
    }

    @GetMapping("/{listingId}")
    public ResponseEntity<ListingResponseDto> getListing(
            @PathVariable String listingId
    ) {
        Listing listing = getListingUseCase.execute(listingId)
                .orElseThrow(() -> new IllegalArgumentException("Listing not found"));
        return ResponseEntity.ok(listingMapper.toResponseDto(listing));
    }

    @GetMapping("/marketplace/active")
    public ResponseEntity<List<ListingResponseDto>> getActiveListings() {
        List<Listing> listings = listActiveListingsUseCase.execute();
        return ResponseEntity.ok(listings.stream()
                .map(listingMapper::toResponseDto)
                .toList());
    }

    @PostMapping("/{listingId}/publish")
    public ResponseEntity<ListingResponseDto> publishListing(
            @PathVariable String listingId
    ) {
        PublishListingCommand command = new PublishListingCommand(listingId);
        Listing listing = publishListingUseCase.execute(command);
        return ResponseEntity.ok(listingMapper.toResponseDto(listing));
    }

    @DeleteMapping("/{listingId}")
    public ResponseEntity<Void> deleteListing(
            @PathVariable String listingId
    ) {
        // Implementation for delete
        return ResponseEntity.noContent().build();
    }
}
