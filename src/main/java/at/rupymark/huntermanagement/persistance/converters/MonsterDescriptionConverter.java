package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.richtypes.MonsterDescription;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class MonsterDescriptionConverter implements AttributeConverter<MonsterDescription, String> {
    @Override
    public String convertToDatabaseColumn(MonsterDescription attribute) {
        return (attribute == null) ? null : attribute.value();
    }

    @Override
    public MonsterDescription convertToEntityAttribute(String dbData) {
        return (dbData == null) ? null : new MonsterDescription(dbData);
    }
}
