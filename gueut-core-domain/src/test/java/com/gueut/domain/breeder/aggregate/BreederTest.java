package com.gueut.domain.breeder.aggregate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Breeder Aggregate Tests")
class BreederTest {

    private String tenantId;
    private String keycloakId;

    @BeforeEach
    void setUp() {
        tenantId = "tenant-123";
        keycloakId = "keycloak-456";
    }

    @Test
    @DisplayName("Créer un éleveur avec des paramètres valides")
    void testCreateBreederWithValidParameters() {
        Breeder breeder = Breeder.builder()
                .tenantId(tenantId)
                .keycloakId(keycloakId)
                .email("farmer@example.com")
                .name("Jean Dupont")
                .location("Provence")
                .registrationNumber("REG-2024-001")
                .verified(false)
                .build();

        assertThat(breeder).isNotNull();
        assertThat(breeder.getId()).isNotNull();
        assertThat(breeder.getEmail()).isEqualTo("farmer@example.com");
        assertThat(breeder.isVerified()).isFalse();
        assertThat(breeder.getStatus()).isEqualTo(Breeder.BreederStatus.ACTIVE);
    }

    @Test
    @DisplayName("Rejeter la création d'un éleveur sans email")
    void testCreateBreederWithoutEmail() {
        assertThatThrownBy(() -> Breeder.builder()
                .tenantId(tenantId)
                .keycloakId(keycloakId)
                .email(null)
                .name("Jean Dupont")
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Email is required");
    }

    @Test
    @DisplayName("Rejeter la création d'un éleveur avec email invalide")
    void testCreateBreederWithInvalidEmail() {
        assertThatThrownBy(() -> Breeder.builder()
                .tenantId(tenantId)
                .keycloakId(keycloakId)
                .email("invalid-email")
                .name("Jean Dupont")
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Invalid email format");
    }

    @Test
    @DisplayName("Vérifier un éleveur")
    void testVerifyBreeder() {
        Breeder breeder = createValidBreeder();
        assertThat(breeder.isVerified()).isFalse();

        breeder.verify();

        assertThat(breeder.isVerified()).isTrue();
    }

    @Test
    @DisplayName("Revérifier un éleveur")
    void testUnverifyBreeder() {
        Breeder breeder = createValidBreeder();
        breeder.verify();
        assertThat(breeder.isVerified()).isTrue();

        breeder.unverify();

        assertThat(breeder.isVerified()).isFalse();
    }

    @Test
    @DisplayName("Suspendre un éleveur")
    void testSuspendBreeder() {
        Breeder breeder = createValidBreeder();
        assertThat(breeder.getStatus()).isEqualTo(Breeder.BreederStatus.ACTIVE);

        breeder.suspend();

        assertThat(breeder.getStatus()).isEqualTo(Breeder.BreederStatus.SUSPENDED);
    }

    @Test
    @DisplayName("Réactiver un éleveur suspendu")
    void testReactivateSuspendedBreeder() {
        Breeder breeder = createValidBreeder();
        breeder.suspend();

        breeder.reactivate();

        assertThat(breeder.getStatus()).isEqualTo(Breeder.BreederStatus.ACTIVE);
    }

    @Test
    @DisplayName("Supprimer un éleveur")
    void testDeleteBreeder() {
        Breeder breeder = createValidBreeder();
        breeder.verify();

        breeder.delete();

        assertThat(breeder.getStatus()).isEqualTo(Breeder.BreederStatus.DELETED);
        assertThat(breeder.isVerified()).isFalse();
    }

    @Test
    @DisplayName("Vérifier qu'un éleveur vérifié et actif peut publier")
    void testVerifiedBreederCanPublishListings() {
        Breeder breeder = createValidBreeder();
        breeder.verify();

        assertThat(breeder.canPublishListings()).isTrue();
    }

    @Test
    @DisplayName("Vérifier qu'un éleveur non vérifié ne peut pas publier")
    void testUnverifiedBreederCannotPublishListings() {
        Breeder breeder = createValidBreeder();

        assertThat(breeder.canPublishListings()).isFalse();
    }

    @Test
    @DisplayName("Vérifier qu'un éleveur suspendu ne peut pas publier")
    void testSuspendedBreederCannotPublishListings() {
        Breeder breeder = createValidBreeder();
        breeder.verify();
        breeder.suspend();

        assertThat(breeder.canPublishListings()).isFalse();
    }

    @Test
    @DisplayName("Un éleveur actif a le statut correct")
    void testActiveBreederStatus() {
        Breeder breeder = createValidBreeder();

        assertThat(breeder.isActive()).isTrue();
    }

    private Breeder createValidBreeder() {
        return Breeder.builder()
                .tenantId(tenantId)
                .keycloakId(keycloakId)
                .email("farmer@example.com")
                .name("Jean Dupont")
                .location("Provence")
                .build();
    }
}
