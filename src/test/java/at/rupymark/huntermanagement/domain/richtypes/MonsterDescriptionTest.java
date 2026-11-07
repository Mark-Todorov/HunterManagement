package at.rupymark.huntermanagement.domain.richtypes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MonsterDescriptionTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new MonsterDescription("This is a low-level inteligence monster").value()).isEqualTo("This is a low-level inteligence monster");
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new MonsterDescription(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_blank_fails() {
        assertThatThrownBy(() -> new MonsterDescription("  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_long_value_fails() {
        var tooLong = "x".repeat(MonsterDescription.MAX_LENGHT + 1);

        assertThatThrownBy(() -> new MonsterDescription(tooLong))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
