package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RankEnumConverter implements AttributeConverter<RankEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(RankEnum rankEnum) {
        return switch (rankEnum) {
            case null -> null;
            case F -> 'F';
            case E -> 'E';
            case D -> 'D';
            case C -> 'C';
            case B -> 'B';
            case A -> 'A';
            case S -> 'S';
        };
    }

    @Override
    public RankEnum convertToEntityAttribute(Character s) {
        return switch (s) {
            case null -> null;
            case 'F', 'f' -> RankEnum.F;
            case 'E', 'e' -> RankEnum.E;
            case 'D', 'd' -> RankEnum.D;
            case 'C', 'c' -> RankEnum.C;
            case 'B', 'b' -> RankEnum.B;
            case 'A', 'a' -> RankEnum.A;
            case 'S', 's' -> RankEnum.S;
            default -> throw DataQualityException.forUnknownEnumValue(RankEnum.class, s);
        };
    }
}
