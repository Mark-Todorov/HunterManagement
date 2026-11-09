package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.common.Description;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DescriptionConverter extends
        AbstractSingleValueConverter<Description, String>{
    public DescriptionConverter() {
        super(Description::new);
    }
}
