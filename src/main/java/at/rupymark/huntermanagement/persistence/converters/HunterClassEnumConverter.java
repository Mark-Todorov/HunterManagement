package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class HunterClassEnumConverter implements AttributeConverter<HunterClassEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(HunterClassEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case DPS -> 'D';
            case TANK -> 'T';
            case SUPPORT -> 'S';
        };
    }

    @Override
    public HunterClassEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'D', 'd' -> HunterClassEnum.DPS;
            case 'T', 't' -> HunterClassEnum.TANK;
            case 'S', 's'-> HunterClassEnum.SUPPORT;
            default -> throw DataQualityException.forUnknownEnumValue(HunterClassEnum.class, c);
        };
    }
}
