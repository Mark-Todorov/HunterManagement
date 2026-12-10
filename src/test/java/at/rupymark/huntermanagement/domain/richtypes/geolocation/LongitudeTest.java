package at.rupymark.huntermanagement.domain.richtypes.geolocation;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LongitudeTest {

    @Test
    void ensure_construction_with_valid_value_works() {
        assertThat(new Longitude(16.3592).value()).isEqualTo(16.3592);
    }

    @Test
    void ensure_construction_with_border_values_works() {
        assertThat(new Longitude(Longitude.MIN).value()).isEqualTo(Longitude.MIN);
        assertThat(new Longitude(Longitude.MAX).value()).isEqualTo(Longitude.MAX);
    }

    @Test
    void ensure_construction_with_null_fails() {
        assertThatThrownBy(() -> new Longitude(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_small_value_fails() {
        assertThatThrownBy(() -> new Longitude(Longitude.MIN - 0.1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_too_big_value_fails() {
        assertThatThrownBy(() -> new Longitude(Longitude.MAX + 0.1))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
