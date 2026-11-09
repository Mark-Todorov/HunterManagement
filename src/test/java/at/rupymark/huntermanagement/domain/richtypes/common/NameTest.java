package at.rupymark.huntermanagement.domain.richtypes.common;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NameTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new Name("Goblin").value()).isEqualTo("Goblin");
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new Name(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_blank_fails() {
        assertThatThrownBy(() -> new Name("  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_long_value_fails() {
        var tooLong = "x".repeat(Name.MAX_LENGTH + 1);

        assertThatThrownBy(() -> new Name(tooLong))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
