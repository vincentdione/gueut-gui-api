package com.gueut.domain.livestock.aggregate;

import com.gueut.domain.livestock.valueobjects.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Animal Aggregate Tests")
class AnimalTest {

    private String tenantId;
    private String ownerId;
    private LocalDateTime birthDate;

    @BeforeEach
    void setUp() {
        tenantId = "tenant-123";
        ownerId = "owner-456";
        birthDate = LocalDateTime.now().minusYears(2);
    }

    @Test
    @DisplayName("Créer un animal avec des paramètres valides")
    void testCreateAnimalWithValidParameters() {
        Animal animal = Animal.builder()
                .tenantId(tenantId)
                .ownerId(ownerId)
                .name("Bélier Jean")
                .gender(AnimalGender.MALE)
                .color("Blanc")
                .breed("Mérinos")
                .type(AnimalType.SHEEP)
                .birthDate(birthDate)
                .pedigree(new Pedigree(null, null))
                .build();

        assertThat(animal).isNotNull();
        assertThat(animal.getId()).isNotNull();
        assertThat(animal.getName()).isEqualTo("Bélier Jean");
        assertThat(animal.getStatus()).isEqualTo(AnimalStatus.ACTIVE);
        assertThat(animal.getTenantId()).isEqualTo(tenantId);
    }

    @Test
    @DisplayName("Rejeter la création d'un animal sans tenant ID")
    void testCreateAnimalWithoutTenantId() {
        assertThatThrownBy(() -> Animal.builder()
                .tenantId(null)
                .ownerId(ownerId)
                .name("Bélier Jean")
                .gender(AnimalGender.MALE)
                .type(AnimalType.SHEEP)
                .birthDate(birthDate)
                .pedigree(new Pedigree(null, null))
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Tenant ID is required");
    }

    @Test
    @DisplayName("Rejeter la création d'un animal sans nom")
    void testCreateAnimalWithoutName() {
        assertThatThrownBy(() -> Animal.builder()
                .tenantId(tenantId)
                .ownerId(ownerId)
                .name(null)
                .gender(AnimalGender.MALE)
                .type(AnimalType.SHEEP)
                .birthDate(birthDate)
                .pedigree(new Pedigree(null, null))
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Animal name is required");
    }

    @Test
    @DisplayName("Rejeter la création d'un animal avec date de naissance future")
    void testCreateAnimalWithFutureBirthDate() {
        LocalDateTime futureBirthDate = LocalDateTime.now().plusYears(1);
        assertThatThrownBy(() -> Animal.builder()
                .tenantId(tenantId)
                .ownerId(ownerId)
                .name("Bélier Jean")
                .gender(AnimalGender.MALE)
                .type(AnimalType.SHEEP)
                .birthDate(futureBirthDate)
                .pedigree(new Pedigree(null, null))
                .build()
        )
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Birth date cannot be in the future");
    }

    @Test
    @DisplayName("Renommer un animal")
    void testRenameAnimal() {
        Animal animal = createValidAnimal();
        String newName = "Nouveau Bélier";

        animal.renameAnimal(newName);

        assertThat(animal.getName()).isEqualTo(newName);
        assertThat(animal.getUpdatedAt()).isNotNull();
    }

    @Test
    @DisplayName("Rejeter le renommage avec un nom vide")
    void testRenameAnimalWithEmptyName() {
        Animal animal = createValidAnimal();

        assertThatThrownBy(() -> animal.renameAnimal(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Animal name cannot be null or empty");
    }

    @Test
    @DisplayName("Mettre à jour la couleur d'un animal")
    void testUpdateAnimalColor() {
        Animal animal = createValidAnimal();
        String newColor = "Noir";

        animal.updateColor(newColor);

        assertThat(animal.getColor()).isEqualTo(newColor);
    }

    @Test
    @DisplayName("Mettre un animal en vente")
    void testPutAnimalForSale() {
        Animal animal = createValidAnimal();
        assertThat(animal.getStatus()).isEqualTo(AnimalStatus.ACTIVE);

        animal.putForSale();

        assertThat(animal.getStatus()).isEqualTo(AnimalStatus.FOR_SALE);
        assertThat(animal.isAvailableForSale()).isFalse();
    }

    @Test
    @DisplayName("Marquer un animal comme vendu")
    void testMarkAnimalAsSold() {
        Animal animal = createValidAnimal();
        animal.putForSale();

        animal.markAsSold();

        assertThat(animal.getStatus()).isEqualTo(AnimalStatus.SOLD);
    }

    @Test
    @DisplayName("Rejeter le marquage comme vendu d'un animal non en vente")
    void testMarkNotForSaleAnimalAsSold() {
        Animal animal = createValidAnimal();

        assertThatThrownBy(animal::markAsSold)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Only animals for sale can be marked as sold");
    }

    @Test
    @DisplayName("Marquer un animal comme décédé")
    void testMarkAnimalAsDeceased() {
        Animal animal = createValidAnimal();

        animal.markAsDeceased();

        assertThat(animal.getStatus()).isEqualTo(AnimalStatus.DECEASED);
        assertThat(animal.isAlive()).isFalse();
    }

    @Test
    @DisplayName("Vérifier qu'un animal vif est alive")
    void testAnimalIsAlive() {
        Animal animal = createValidAnimal();

        assertThat(animal.isAlive()).isTrue();
    }

    @Test
    @DisplayName("Rejeter la mise en vente d'un animal décédé")
    void testCannotPutDeceasedAnimalForSale() {
        Animal animal = createValidAnimal();
        animal.markAsDeceased();

        assertThatThrownBy(animal::putForSale)
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Cannot put a sold or deceased animal for sale");
    }

    private Animal createValidAnimal() {
        return Animal.builder()
                .tenantId(tenantId)
                .ownerId(ownerId)
                .name("Bélier Jean")
                .gender(AnimalGender.MALE)
                .color("Blanc")
                .breed("Mérinos")
                .type(AnimalType.SHEEP)
                .birthDate(birthDate)
                .pedigree(new Pedigree(null, null))
                .build();
    }
}
