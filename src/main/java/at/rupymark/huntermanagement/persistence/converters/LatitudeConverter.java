package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.geolocation.Latitude;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class LatitudeConverter extends
        AbstractSingleValueConverter<Latitude, Double>{
    public LatitudeConverter() {
        super(Latitude::new);
    }
}
