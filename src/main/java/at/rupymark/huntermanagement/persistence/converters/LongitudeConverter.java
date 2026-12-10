package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.geolocation.Longitude;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class LongitudeConverter extends
        AbstractSingleValueConverter<Longitude, Double>{
    public LongitudeConverter() {
        super(Longitude::new);
    }
}
