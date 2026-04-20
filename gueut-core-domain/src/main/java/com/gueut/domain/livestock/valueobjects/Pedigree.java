package com.gueut.domain.livestock.valueobjects;

import com.gueut.domain.shared.ValueObject;
import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Value Object représentant la généalogie (père, mère)
 */
@Getter
@EqualsAndHashCode(callSuper = true)
public class Pedigree extends ValueObject {
    private final String fatherId;
    private final String motherId;

    public Pedigree(String fatherId, String motherId) {
        this.fatherId = fatherId;
        this.motherId = motherId;
    }

    public boolean hasParents() {
        return fatherId != null || motherId != null;
    }
}
