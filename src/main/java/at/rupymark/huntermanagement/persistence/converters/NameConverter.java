package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.common.Name;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class NameConverter extends
        AbstractSingleValueConverter<Name, String>{
    public NameConverter() {
        super(Name::new);
    }
}