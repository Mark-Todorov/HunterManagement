package at.rupymark.huntermanagement.domain.richtypes.common;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;

import java.math.BigDecimal;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensurePositive;

public record Money(BigDecimal value) implements SingleValue<BigDecimal> {

    public static final int PRECISION = 15;
    public static final int SCALE = 2;

    public Money {
        value = ensurePositive(value);
    }
}
