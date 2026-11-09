package at.rupymark.huntermanagement.domain.richtypes.common;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensureWithinMaxLength;

public record Description(String value) implements SingleValue<String> {

    public static final int MAX_LENGTH = 4096;

    public Description {
        value = ensureWithinMaxLength(value, MAX_LENGTH);
    }
}
