package at.rupymark.huntermanagement.domain.valueobjects;

import at.rupymark.huntermanagement.domain.richtypes.geolocation.Latitude;
import at.rupymark.huntermanagement.domain.richtypes.geolocation.Longitude;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class GeoLocationTest {

    @Test
    void ensure_construction_with_valid_values_works() {
        var location = new GeoLocation(new Longitude(16.3592), new Latitude(48.1937));

        assertThat(location.longitude()).isEqualTo(new Longitude(16.3592));
        assertThat(location.latitude()).isEqualTo(new Latitude(48.1937));
    }

    @Test
    void ensure_construction_with_null_longitude_fails() {
        assertThatThrownBy(() -> new GeoLocation(null, new Latitude(48.1937)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void ensure_construction_with_null_latitude_fails() {
        assertThatThrownBy(() -> new GeoLocation(new Longitude(16.3592), null))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
