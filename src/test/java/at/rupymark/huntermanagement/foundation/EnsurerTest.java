package at.rupymark.huntermanagement.foundation;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class EnsurerTest {

    @Test
    void ensure_positive_returns_positive_value() {
        var value = new BigDecimal("0.01");

        assertThat(Ensurer.ensurePositive(value)).isSameAs(value);
    }

    @Test
    void ensure_positive_fails_for_null() {
        assertThatThrownBy(() -> Ensurer.ensurePositive(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_positive_fails_for_zero() {
        assertThatThrownBy(() -> Ensurer.ensurePositive(BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_positive_fails_for_negative_value() {
        assertThatThrownBy(() -> Ensurer.ensurePositive(new BigDecimal("-0.01")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("-0.01");
    }

    @Test
    void ensure_within_range_accepts_values_inside_and_on_the_borders() {
        assertThat(Ensurer.ensureWithinRange(0.0, -90, 90)).isEqualTo(0.0);
        assertThat(Ensurer.ensureWithinRange(-90.0, -90, 90)).isEqualTo(-90.0);
        assertThat(Ensurer.ensureWithinRange(90.0, -90, 90)).isEqualTo(90.0);
    }

    @Test
    void ensure_within_range_fails_for_null() {
        assertThatThrownBy(() -> Ensurer.ensureWithinRange(null, -90, 90))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_within_range_fails_for_values_outside() {
        assertThatThrownBy(() -> Ensurer.ensureWithinRange(-90.1, -90, 90))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Ensurer.ensureWithinRange(90.1, -90, 90))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("90.1");
    }
}
