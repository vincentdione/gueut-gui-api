package com.gueut.adapters.rest.mapper;

import com.gueut.adapters.rest.dto.AnimalResponseDto;
import com.gueut.adapters.rest.dto.CreateAnimalRequestDto;
import com.gueut.adapters.rest.dto.UpdateAnimalRequestDto;
import com.gueut.application.usecases.animal.CreateAnimalCommand;
import com.gueut.application.usecases.animal.UpdateAnimalCommand;
import com.gueut.domain.livestock.aggregate.Animal;
import com.gueut.domain.livestock.valueobjects.Pedigree;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-20T15:17:02+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Ubuntu)"
)
@Component
public class AnimalMapperImpl implements AnimalMapper {

    @Override
    public CreateAnimalCommand toCreateCommand(CreateAnimalRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        String name = null;
        String gender = null;
        String color = null;
        String breed = null;
        String type = null;
        String birthDate = null;
        String fatherId = null;
        String motherId = null;

        name = dto.getName();
        gender = dto.getGender();
        color = dto.getColor();
        breed = dto.getBreed();
        type = dto.getType();
        birthDate = dto.getBirthDate();
        fatherId = dto.getFatherId();
        motherId = dto.getMotherId();

        CreateAnimalCommand createAnimalCommand = new CreateAnimalCommand( name, gender, color, breed, type, birthDate, fatherId, motherId );

        return createAnimalCommand;
    }

    @Override
    public UpdateAnimalCommand toUpdateCommand(String animalId, UpdateAnimalRequestDto dto) {
        if ( animalId == null && dto == null ) {
            return null;
        }

        String name = null;
        String color = null;
        if ( dto != null ) {
            name = dto.getName();
            color = dto.getColor();
        }
        String animalId1 = null;
        animalId1 = animalId;

        UpdateAnimalCommand updateAnimalCommand = new UpdateAnimalCommand( animalId1, name, color );

        return updateAnimalCommand;
    }

    @Override
    public AnimalResponseDto toResponseDto(Animal animal) {
        if ( animal == null ) {
            return null;
        }

        AnimalResponseDto.AnimalResponseDtoBuilder animalResponseDto = AnimalResponseDto.builder();

        animalResponseDto.fatherId( animalPedigreeFatherId( animal ) );
        animalResponseDto.motherId( animalPedigreeMotherId( animal ) );
        animalResponseDto.id( animal.getId() );
        animalResponseDto.name( animal.getName() );
        animalResponseDto.color( animal.getColor() );
        animalResponseDto.breed( animal.getBreed() );
        animalResponseDto.birthDate( animal.getBirthDate() );
        animalResponseDto.createdAt( animal.getCreatedAt() );
        animalResponseDto.updatedAt( animal.getUpdatedAt() );

        animalResponseDto.gender( animal.getGender().getValue() );
        animalResponseDto.type( animal.getType().getValue() );
        animalResponseDto.status( animal.getStatus().getValue() );

        return animalResponseDto.build();
    }

    private String animalPedigreeFatherId(Animal animal) {
        if ( animal == null ) {
            return null;
        }
        Pedigree pedigree = animal.getPedigree();
        if ( pedigree == null ) {
            return null;
        }
        String fatherId = pedigree.getFatherId();
        if ( fatherId == null ) {
            return null;
        }
        return fatherId;
    }

    private String animalPedigreeMotherId(Animal animal) {
        if ( animal == null ) {
            return null;
        }
        Pedigree pedigree = animal.getPedigree();
        if ( pedigree == null ) {
            return null;
        }
        String motherId = pedigree.getMotherId();
        if ( motherId == null ) {
            return null;
        }
        return motherId;
    }
}
