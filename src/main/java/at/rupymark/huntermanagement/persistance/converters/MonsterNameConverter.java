package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.richtypes.MonsterName;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class MonsterNameConverter implements AttributeConverter<MonsterName, String> {
    @Override
    public String convertToDatabaseColumn(MonsterName attribute) {
        return (attribute == null) ? null : attribute.value();
    }

    @Override
    public MonsterName convertToEntityAttribute(String dbData) {
        return (dbData == null) ? null : new MonsterName(dbData);
    }
}
