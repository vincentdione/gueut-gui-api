package com.gueut.domain.shared;

import java.util.UUID;

/**
 * Générateur d'ID unique
 */
public class IdGenerator {
    public static String generateId() {
        return UUID.randomUUID().toString();
    }
}
