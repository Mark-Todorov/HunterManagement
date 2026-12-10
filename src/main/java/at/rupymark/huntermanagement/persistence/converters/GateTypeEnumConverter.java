package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.GateTypeEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class GateTypeEnumConverter implements AttributeConverter<GateTypeEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(GateTypeEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case NORMAL -> 'N';
            case RED_GATE -> 'R';
            case DOUBLE_DUNGEON -> 'D';
            case MAZE -> 'M';
        };
    }

    @Override
    public GateTypeEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'N', 'n' -> GateTypeEnum.NORMAL;
            case 'R', 'r' -> GateTypeEnum.RED_GATE;
            case 'D', 'd' -> GateTypeEnum.DOUBLE_DUNGEON;
            case 'M', 'm' -> GateTypeEnum.MAZE;
            default -> throw DataQualityException.forUnknownEnumValue(GateTypeEnum.class, c);
        };
    }
}
