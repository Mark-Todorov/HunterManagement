package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class SkillCategoryEnumConverter implements AttributeConverter<SkillCategoryEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(SkillCategoryEnum attribute) {
        return switch (attribute){
            case null -> null;
            case ATTACK -> 'A';
            case DEFENSE -> 'D';
            case BUFF ->  'B';
            case HEALING -> 'H';
        };
    }

    @Override
    public SkillCategoryEnum convertToEntityAttribute(Character c) {
        return switch (c){
            case null -> null;
            case 'A', 'a' -> SkillCategoryEnum.ATTACK;
            case 'D', 'd' -> SkillCategoryEnum.DEFENSE;
            case 'B', 'b' -> SkillCategoryEnum.BUFF;
            case 'H', 'h' -> SkillCategoryEnum.HEALING;
            default -> throw DataQualityException.forUnknownEnumValue(SkillCategoryEnum.class, c);
        };
    }
}
