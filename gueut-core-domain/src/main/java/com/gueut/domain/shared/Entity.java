package com.gueut.domain.shared;

import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Base Entity - tous les agrégats et entités héritent de cette classe
 * Garantit l'identité par ID
 */
@Getter
@EqualsAndHashCode(of = "id")
public abstract class Entity {
    protected String id;

    protected Entity(String id) {
        this.id = id;
    }

    protected Entity() {}
}
