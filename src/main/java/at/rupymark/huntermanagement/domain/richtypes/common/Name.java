package at.rupymark.huntermanagement.domain.richtypes.common;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensureWithinMaxLength;

public record Name(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 128;

    public Name {
        value = ensureWithinMaxLength(value, MAX_LENGTH);
    }
}
