package at.rupymark.huntermanagement.domain.richtypes.common;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MoneyTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new Money(new BigDecimal("1500.50")).value()).isEqualTo(new BigDecimal("1500.50"));
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new Money(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_zero_fails() {
        assertThatThrownBy(() -> new Money(BigDecimal.ZERO))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_negative_value_fails() {
        assertThatThrownBy(() -> new Money(new BigDecimal("-10")))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
