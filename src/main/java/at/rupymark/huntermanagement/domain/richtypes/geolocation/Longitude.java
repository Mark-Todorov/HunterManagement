package at.rupymark.huntermanagement.domain.richtypes.geolocation;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensureWithinRange;

public record Longitude(Double value) implements SingleValue<Double> {

    public static final double MIN = -180;
    public static final double MAX = 180;

    public Longitude {
        value = ensureWithinRange(value, MIN, MAX);
    }
}
