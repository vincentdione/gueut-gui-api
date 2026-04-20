package com.gueut.domain.shared;

import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Base Value Object - tous les value objects héritent de cette classe
 * Garantit l'immuabilité et l'égalité basée sur le contenu
 */
@Getter
@EqualsAndHashCode
public abstract class ValueObject {
    // Les value objects sont immuables et comparables par valeur
}
