package at.rupymark.huntermanagement.domain.richtypes.common;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DescriptionTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new Description("This is a low-level inteligence monster").value()).isEqualTo("This is a low-level inteligence monster");
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new Description(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_blank_fails() {
        assertThatThrownBy(() -> new Description("  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_long_value_fails() {
        var tooLong = "x".repeat(Description.MAX_LENGTH + 1);

        assertThatThrownBy(() -> new Description(tooLong))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
