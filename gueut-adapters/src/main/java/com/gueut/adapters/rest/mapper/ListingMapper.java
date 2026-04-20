package com.gueut.adapters.rest.mapper;

import com.gueut.adapters.rest.dto.CreateListingRequestDto;
import com.gueut.adapters.rest.dto.ListingResponseDto;
import com.gueut.application.usecases.listing.CreateListingCommand;
import com.gueut.domain.marketplace.aggregate.Listing;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper pour les DTOs Listing
 */
@Mapper(componentModel = "spring")
public interface ListingMapper {
    CreateListingCommand toCreateCommand(CreateListingRequestDto dto);

    @Mapping(target = "status", expression = "java(listing.getStatus().name())")
    ListingResponseDto toResponseDto(Listing listing);
}
