package com.gueut.adapters.rest.mapper;

import com.gueut.adapters.rest.dto.BreederResponseDto;
import com.gueut.domain.breeder.aggregate.Breeder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper pour les DTOs Breeder
 */
@Mapper(componentModel = "spring")
public interface BreederMapper {
    @Mapping(target = "status", expression = "java(breeder.getStatus().name())")
    BreederResponseDto toResponseDto(Breeder breeder);
}
