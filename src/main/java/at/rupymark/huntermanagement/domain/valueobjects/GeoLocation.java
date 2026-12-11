package at.rupymark.huntermanagement.domain.valueobjects;

import at.rupymark.huntermanagement.domain.richtypes.geolocation.Latitude;
import at.rupymark.huntermanagement.domain.richtypes.geolocation.Longitude;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import static at.rupymark.huntermanagement.foundation.Ensurer.ensureNotNull;

@Embeddable
public record GeoLocation(
        @Column(name = "longitude")
        Longitude longitude,

        @Column(name = "latitude")
        Latitude latitude
) {
    public GeoLocation {
        ensureNotNull(longitude);
        ensureNotNull(latitude);
    }
}
