package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.SkillMasteryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class SkillMasteryEnumConverter implements AttributeConverter<SkillMasteryEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(SkillMasteryEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case NOVICE -> 'N';
            case ADVANCED -> 'A';
            case EXPERT -> 'E';
            case MASTER -> 'M';
        };
    }

    @Override
    public SkillMasteryEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'N', 'n' -> SkillMasteryEnum.NOVICE;
            case 'A', 'a' -> SkillMasteryEnum.ADVANCED;
            case 'E', 'e' -> SkillMasteryEnum.EXPERT;
            case 'M', 'm' -> SkillMasteryEnum.MASTER;
            default -> throw DataQualityException.forUnknownEnumValue(SkillMasteryEnum.class, c);
        };
    }
}
