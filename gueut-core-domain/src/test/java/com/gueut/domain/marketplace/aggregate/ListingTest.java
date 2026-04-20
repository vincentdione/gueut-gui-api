package com.gueut.domain.marketplace.aggregate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Listing Aggregate Tests")
class ListingTest {

    private String tenantId;
    private String breederId;
    private String animalId;

    @BeforeEach
    void setUp() {
        tenantId = "tenant-123";
        breederId = "breeder-456";
        animalId = "animal-789";
    }

    @Test
    @DisplayName("Créer une annonce avec des paramètres valides")
    void testCreateListingWithValidParameters() {
        Listing listing = Listing.builder()
                .tenantId(tenantId)
                .breederId(breederId)
                .animalId(animalId)
                .title("Magnifique bélier à vendre")
                .description("Animal de race Mérinos...")
                .price(new BigDecimal("500.00"))
                .build();

        assertThat(listing).isNotNull();
        assertThat(listing.getId()).isNotNull();
        assertThat(listing.getStatus()).isEqualTo(Listing.ListingStatus.DRAFT);
        assertThat(listing.getPrice()).isEqualTo(new BigDecimal("500.00"));
    }

    @Test
    @DisplayName("Rejeter la création d'une annonce sans titre")
    void testCreateListingWithoutTitle() {
        assertThatThrownBy(() -> Listing.builder()
                .tenantId(tenantId)
                .breederId(breederId)
                .animalId(animalId)
                .title(null)
                .description("Description")
                .price(new BigDecimal("500.00"))
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Listing title is required");
    }

    @Test
    @DisplayName("Rejeter la création d'une annonce avec prix invalide")
    void testCreateListingWithInvalidPrice() {
        assertThatThrownBy(() -> Listing.builder()
                .tenantId(tenantId)
                .breederId(breederId)
                .animalId(animalId)
                .title("Titre")
                .description("Description")
                .price(BigDecimal.ZERO)
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Listing price must be greater than 0");
    }

    @Test
    @DisplayName("Publier une annonce brouillon")
    void testPublishDraftListing() {
        Listing listing = createValidListing();
        assertThat(listing.getStatus()).isEqualTo(Listing.ListingStatus.DRAFT);

        listing.publish();

        assertThat(listing.getStatus()).isEqualTo(Listing.ListingStatus.ACTIVE);
        assertThat(listing.getPublishedAt()).isNotNull();
    }

    @Test
    @DisplayName("Rejeter la publication d'une annonce non brouillon")
    void testCannotPublishActiveListing() {
        Listing listing = createValidListing();
        listing.publish();

        assertThatThrownBy(listing::publish)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Only draft listings can be published");
    }

    @Test
    @DisplayName("Marquer une annonce comme vendue")
    void testMarkListingAsSold() {
        Listing listing = createValidListing();
        listing.publish();

        listing.markAsSold();

        assertThat(listing.getStatus()).isEqualTo(Listing.ListingStatus.SOLD);
        assertThat(listing.getSoldAt()).isNotNull();
    }

    @Test
    @DisplayName("Rejeter le marquage comme vendu d'une annonce non active")
    void testCannotMarkDraftListingAsSold() {
        Listing listing = createValidListing();

        assertThatThrownBy(listing::markAsSold)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Only active listings can be marked as sold");
    }

    @Test
    @DisplayName("Annuler une annonce brouillon")
    void testCancelDraftListing() {
        Listing listing = createValidListing();

        listing.cancel();

        assertThat(listing.getStatus()).isEqualTo(Listing.ListingStatus.CANCELLED);
    }

    @Test
    @DisplayName("Rejeter l'annulation d'une annonce vendue")
    void testCannotCancelSoldListing() {
        Listing listing = createValidListing();
        listing.publish();
        listing.markAsSold();

        assertThatThrownBy(listing::cancel)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Cannot cancel a sold listing");
    }

    @Test
    @DisplayName("Vérifier qu'une annonce brouillon peut être publiée")
    void testDraftListingCanBePublished() {
        Listing listing = createValidListing();

        assertThat(listing.canBePublished()).isTrue();
    }

    @Test
    @DisplayName("Vérifier qu'une annonce active est active")
    void testActiveListingIsActive() {
        Listing listing = createValidListing();
        listing.publish();

        assertThat(listing.isActive()).isTrue();
    }

    private Listing createValidListing() {
        return Listing.builder()
                .tenantId(tenantId)
                .breederId(breederId)
                .animalId(animalId)
                .title("Magnifique bélier à vendre")
                .description("Animal de race Mérinos...")
                .price(new BigDecimal("500.00"))
                .build();
    }
}
