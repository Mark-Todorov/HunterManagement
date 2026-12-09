package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.ItemCategoryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ItemCategoryEnumConverter implements AttributeConverter<ItemCategoryEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(ItemCategoryEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case WEAPON -> 'W';
            case ARMOR -> 'A';
            case CONSUMABLE -> 'C';
            case MAGIC_STONE -> 'M';
        };
    }

    @Override
    public ItemCategoryEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'W', 'w' -> ItemCategoryEnum.WEAPON;
            case 'A', 'a' -> ItemCategoryEnum.ARMOR;
            case 'C', 'c' -> ItemCategoryEnum.CONSUMABLE;
            case 'M', 'm' -> ItemCategoryEnum.MAGIC_STONE;
            default -> throw DataQualityException.forUnknownEnumValue(ItemCategoryEnum.class, c);
        };
    }
}
