package at.rupymark.huntermanagement.domain.richtypes.geolocation;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LatitudeTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new Latitude(48.1937).value()).isEqualTo(48.1937);
    }

    @Test
    void ensure_construction_with_border_values_works() {
        assertThat(new Latitude(Latitude.MIN).value()).isEqualTo(Latitude.MIN);
        assertThat(new Latitude(Latitude.MAX).value()).isEqualTo(Latitude.MAX);
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new Latitude(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_small_value_fails() {
        assertThatThrownBy(() -> new Latitude(Latitude.MIN - 0.1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_big_value_fails() {
        assertThatThrownBy(() -> new Latitude(Latitude.MAX + 0.1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
