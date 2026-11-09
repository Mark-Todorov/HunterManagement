package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.RaidStatusEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RaidStatusEnumConverter implements AttributeConverter<RaidStatusEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(RaidStatusEnum attribute) {
        return switch (attribute){
            case null -> null;
            case PLANNED -> 'P';
            case IN_PROGRESS -> 'I';
            case COMPLETED -> 'C';
            case FAILED -> 'F';
        };
    }

    @Override
    public RaidStatusEnum convertToEntityAttribute(Character c) {
        return switch (c){
            case null -> null;
            case 'P', 'p' -> RaidStatusEnum.PLANNED;
            case 'I', 'i' -> RaidStatusEnum.IN_PROGRESS;
            case 'C', 'c' -> RaidStatusEnum.COMPLETED;
            case 'F', 'f' -> RaidStatusEnum.FAILED;
            default -> throw DataQualityException.forUnknownEnumValue(RaidStatusEnum.class, c);
        };
    }
}
