package com.gueut.domain.livestock.valueobjects;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("AnimalType Value Object Tests")
class AnimalTypeTest {

    @Test
    @DisplayName("Créer un type d'animal valide")
    void testCreateValidAnimalType() {
        AnimalType type = AnimalType.SHEEP;
        assertThat(type.getValue()).isEqualTo("SHEEP");
    }

    @ParameterizedTest
    @ValueSource(strings = {"SHEEP", "DOG", "GOAT", "CATTLE"})
    @DisplayName("Créer tous les types d'animaux valides")
    void testCreateAllValidTypes(String typeName) {
        AnimalType type = AnimalType.of(typeName);
        assertThat(type).isNotNull();
    }

    @Test
    @DisplayName("Rejeter un type d'animal invalide")
    void testCreateInvalidAnimalType() {
        assertThatThrownBy(() -> AnimalType.of("INVALID"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown animal type");
    }

    @Test
    @DisplayName("Vérifier l'égalité des value objects")
    void testAnimalTypeEquality() {
        AnimalType type1 = AnimalType.SHEEP;
        AnimalType type2 = AnimalType.SHEEP;
        
        assertThat(type1).isEqualTo(type2);
    }
}

@DisplayName("AnimalGender Value Object Tests")
class AnimalGenderTest {

    @ParameterizedTest
    @ValueSource(strings = {"MALE", "FEMALE", "UNKNOWN"})
    @DisplayName("Créer tous les genres valides")
    void testCreateAllValidGenders(String gender) {
        AnimalGender animalGender = AnimalGender.of(gender);
        assertThat(animalGender).isNotNull();
    }

    @Test
    @DisplayName("Rejeter un genre invalide")
    void testCreateInvalidGender() {
        assertThatThrownBy(() -> AnimalGender.of("INVALID"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown gender");
    }
}

@DisplayName("AnimalStatus Value Object Tests")
class AnimalStatusTest {

    @ParameterizedTest
    @ValueSource(strings = {"ACTIVE", "SOLD", "FOR_SALE", "DECEASED"})
    @DisplayName("Créer tous les statuts valides")
    void testCreateAllValidStatus(String status) {
        AnimalStatus animalStatus = AnimalStatus.of(status);
        assertThat(animalStatus).isNotNull();
    }

    @Test
    @DisplayName("Rejeter un statut invalide")
    void testCreateInvalidStatus() {
        assertThatThrownBy(() -> AnimalStatus.of("INVALID"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Unknown animal status");
    }
}

@DisplayName("Pedigree Value Object Tests")
class PedigreeTest {

    @Test
    @DisplayName("Créer une pedigree avec père et mère")
    void testCreatePedigreeWithParents() {
        Pedigree pedigree = new Pedigree("father-id", "mother-id");
        
        assertThat(pedigree.getFatherId()).isEqualTo("father-id");
        assertThat(pedigree.getMotherId()).isEqualTo("mother-id");
        assertThat(pedigree.getFatherId()).isNotNull().isNotEmpty();
    }

    @Test
    @DisplayName("Créer une pedigree sans parents")
    void testCreatePedigreeWithoutParents() {
        Pedigree pedigree = new Pedigree(null, null);
        
        assertThat(pedigree.getFatherId()).isNull();
        assertThat(pedigree.getMotherId()).isNull();
    }

    @Test
    @DisplayName("Vérifier l'égalité des pedigrees")
    void testPedigreeEquality() {
        Pedigree pedigree1 = new Pedigree("father-id", "mother-id");
        Pedigree pedigree2 = new Pedigree("father-id", "mother-id");
        
        assertThat(pedigree1).isEqualTo(pedigree2);
    }
}
