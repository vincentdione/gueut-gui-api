package com.gueut.config;

import com.gueut.application.ports.out.*;
import com.gueut.application.usecases.animal.*;
import com.gueut.application.usecases.document.GenerateAnimalCertificateUseCase;
import com.gueut.application.usecases.listing.CreateListingUseCase;
import com.gueut.application.usecases.listing.PublishListingUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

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
    public GenerateAnimalCertificateUseCase generateAnimalCertificateUseCase(
            AnimalRepository animalRepository,
            PdfGenerator pdfGenerator,
            SecurityProvider securityProvider
    ) {
        return new GenerateAnimalCertificateUseCase(animalRepository, pdfGenerator, securityProvider);
    }
}
