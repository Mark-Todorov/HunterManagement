package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import at.rupymark.huntermanagement.domain.enums.HunterStatusEnum;
import at.rupymark.huntermanagement.persistance.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class HunterStatusEnumConverter implements AttributeConverter<HunterStatusEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(HunterStatusEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case ACTIVE -> 'A';
            case INJURED -> 'I';
            case RETIRED -> 'R';
            case DECEASED -> 'D';
        };
    }

    @Override
    public HunterStatusEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'A', 'a' -> HunterStatusEnum.ACTIVE;
            case 'I', 'i' -> HunterStatusEnum.INJURED;
            case 'R', 'r'-> HunterStatusEnum.RETIRED;
            case 'D', 'd' -> HunterStatusEnum.DECEASED;
            default -> throw DataQualityException.forUnknownEnumValue(HunterStatusEnum.class, c);
        };
    }
}
