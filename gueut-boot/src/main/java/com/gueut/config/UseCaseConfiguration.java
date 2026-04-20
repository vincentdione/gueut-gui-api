package com.gueut.config;

import com.gueut.application.ports.out.*;
import com.gueut.application.usecases.animal.*;
import com.gueut.application.usecases.breeder.*;
import com.gueut.application.usecases.document.GenerateAnimalCertificateUseCase;
import com.gueut.application.usecases.listing.*;
import com.gueut.adapters.rest.mapper.AnimalMapper;
import com.gueut.adapters.rest.mapper.ListingMapper;
import com.gueut.adapters.rest.mapper.BreederMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.mapstruct.factory.Mappers;

/**
 * Configuration des Use Cases (Application Layer)
 */
@Configuration
public class UseCaseConfiguration {

    @Bean
    public CreateAnimalUseCase createAnimalUseCase(
            AnimalRepository animalRepository,
            SecurityProvider securityProvider
    ) {
        return new CreateAnimalUseCase(animalRepository, securityProvider);
    }

    @Bean
    public GetAnimalUseCase getAnimalUseCase(
            AnimalRepository animalRepository,
            SecurityProvider securityProvider
    ) {
        return new GetAnimalUseCase(animalRepository, securityProvider);
    }

    @Bean
    public ListAnimalsByTenantUseCase listAnimalsByTenantUseCase(
            AnimalRepository animalRepository,
            SecurityProvider securityProvider
    ) {
        return new ListAnimalsByTenantUseCase(animalRepository, securityProvider);
    }

    @Bean
    public UpdateAnimalUseCase updateAnimalUseCase(
            AnimalRepository animalRepository,
            SecurityProvider securityProvider
    ) {
        return new UpdateAnimalUseCase(animalRepository, securityProvider);
    }

    @Bean
    public CreateListingUseCase createListingUseCase(
            ListingRepository listingRepository,
            AnimalRepository animalRepository,
            BreederRepository breederRepository,
            SecurityProvider securityProvider
    ) {
        return new CreateListingUseCase(listingRepository, animalRepository, breederRepository, securityProvider);
    }

    @Bean
    public PublishListingUseCase publishListingUseCase(
            ListingRepository listingRepository,
            SecurityProvider securityProvider
    ) {
        return new PublishListingUseCase(listingRepository, securityProvider);
    }

    @Bean
    public GetListingUseCase getListingUseCase(
            ListingRepository listingRepository
    ) {
        return new GetListingUseCase(listingRepository);
    }

    @Bean
    public ListActiveListingsUseCase listActiveListingsUseCase(
            ListingRepository listingRepository
    ) {
        return new ListActiveListingsUseCase(listingRepository);
    }

    @Bean
    public GetBreederUseCase getBreederUseCase(
            BreederRepository breederRepository
    ) {
        return new GetBreederUseCase(breederRepository);
    }

    @Bean
    public ListBreedersUseCase listBreedersUseCase(
            BreederRepository breederRepository
    ) {
        return new ListBreedersUseCase(breederRepository);
    }

    @Bean
    public CreateBreederUseCase createBreederUseCase(
            BreederRepository breederRepository
    ) {
        return new CreateBreederUseCase(breederRepository);
    }

    @Bean
    public UpdateBreederUseCase updateBreederUseCase(
            BreederRepository breederRepository
    ) {
        return new UpdateBreederUseCase(breederRepository);
    }

    @Bean
    public DeleteBreederUseCase deleteBreederUseCase(
            BreederRepository breederRepository
    ) {
        return new DeleteBreederUseCase(breederRepository);
    }

    @Bean
    public VerifyBreederUseCase verifyBreederUseCase(
            BreederRepository breederRepository
    ) {
        return new VerifyBreederUseCase(breederRepository);
    }

    // Mappers
    @Bean
    public ListingMapper listingMapper() {
        return Mappers.getMapper(ListingMapper.class);
    }

    @Bean
    public BreederMapper breederMapper() {
        return Mappers.getMapper(BreederMapper.class);
    }

    @Bean
    public AnimalMapper animalMapper() {
        return Mappers.getMapper(AnimalMapper.class);
    }

    @Bean
    public GenerateAnimalCertificateUseCase generateAnimalCertificateUseCase(
            AnimalRepository animalRepository,
            PdfGenerator pdfGenerator,
            SecurityProvider securityProvider
    ) {
        return new GenerateAnimalCertificateUseCase(animalRepository, pdfGenerator, securityProvider);
    }
}
