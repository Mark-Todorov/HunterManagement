package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.ItemConditionEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ItemConditionEnumConverter implements AttributeConverter<ItemConditionEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(ItemConditionEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case NEW -> 'N';
            case USED -> 'U';
            case DAMAGED -> 'D';
            case BROKEN -> 'B';
        };
    }

    @Override
    public ItemConditionEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'N', 'n' -> ItemConditionEnum.NEW;
            case 'U', 'u' -> ItemConditionEnum.USED;
            case 'D', 'd' -> ItemConditionEnum.DAMAGED;
            case 'B', 'b' -> ItemConditionEnum.BROKEN;
            default -> throw DataQualityException.forUnknownEnumValue(ItemConditionEnum.class, c);
        };
    }
}
