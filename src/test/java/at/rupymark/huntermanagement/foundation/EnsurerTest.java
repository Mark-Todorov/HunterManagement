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
}
