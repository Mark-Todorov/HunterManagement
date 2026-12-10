package at.rupymark.huntermanagement.domain.richtypes.geolocation;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensureWithinRange;

public record Latitude(Double value) implements SingleValue<Double> {

    public static final double MIN = -90;
    public static final double MAX = 90;

    public Latitude {
        value = ensureWithinRange(value, MIN, MAX);
    }
}
