package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.DungeonStatusEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DungeonStatusEnumConverter implements AttributeConverter<DungeonStatusEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(DungeonStatusEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case OPEN -> 'O';
            case CLOSED -> 'C';
            case CLEARED -> 'L';
            case BREAK -> 'B';
        };
    }

    @Override
    public DungeonStatusEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'O', 'o' -> DungeonStatusEnum.OPEN;
            case 'C', 'c' -> DungeonStatusEnum.CLOSED;
            case 'L', 'l' -> DungeonStatusEnum.CLEARED;
            case 'B', 'b' -> DungeonStatusEnum.BREAK;
            default -> throw DataQualityException.forUnknownEnumValue(DungeonStatusEnum.class, c);
        };
    }
}
