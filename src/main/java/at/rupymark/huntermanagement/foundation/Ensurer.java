package at.rupymark.huntermanagement.foundation;

import java.math.BigDecimal;

public final class Ensurer {
    public Ensurer() {
    }

    public static <T> T ensureNotNull(T object) {
        if (object == null) {
            throw new IllegalArgumentException("object cannot be null!");
        }
        return object;
    }

    public static String ensureNotBlank(String value) {
        ensureNotNull(value);
        if (value.isBlank()) {
            throw new IllegalArgumentException("value cannot be blank!");
        }
        return value;
    }

    public static String ensureWithinMaxLength(String value, int maxLength) {
        ensureNotBlank(value);
        if (value.length() > maxLength) {
            var msg = "Received a String value '%s', which was longer than the max length of %d!"
                    .formatted(value, maxLength);
            throw new IllegalArgumentException(msg);
        }
        return value;
    }

    public static BigDecimal ensurePositive(BigDecimal value) {
        ensureNotNull(value);
        if (value.signum() <= 0) {
            var msg = "Received a value '%s', which was not positive!".formatted(value);
            throw new IllegalArgumentException(msg);
        }
        return value;
    }

    public static Double ensureWithinRange(Double value, double min, double max) {
        ensureNotNull(value);
        if (value < min || value > max) {
            var msg = "Received a value '%s', which was not within the range [%s, %s]!".formatted(value, min, max);
            throw new IllegalArgumentException(msg);
        }
        return value;
    }
}
