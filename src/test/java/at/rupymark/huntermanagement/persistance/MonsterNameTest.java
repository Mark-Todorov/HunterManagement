package at.rupymark.huntermanagement.persistance;

import at.rupymark.huntermanagement.domain.richtypes.MonsterName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class MonsterNameTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new MonsterName("Goblin").value()).isEqualTo("Goblin");
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new MonsterName(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_blank_fails() {
        assertThatThrownBy(() -> new MonsterName("  "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_long_value_fails() {
        var tooLong = "x".repeat(MonsterName.MAX_LENGHT + 1);

        assertThatThrownBy(() -> new MonsterName(tooLong))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
