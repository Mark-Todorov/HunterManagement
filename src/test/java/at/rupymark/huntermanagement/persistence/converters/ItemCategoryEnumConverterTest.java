package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.ItemCategoryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ItemCategoryEnumConverterTest {

    private final ItemCategoryEnumConverter converter = new ItemCategoryEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(ItemCategoryEnum.WEAPON)).isEqualTo('W');
        assertThat(converter.convertToDatabaseColumn(ItemCategoryEnum.ARMOR)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(ItemCategoryEnum.CONSUMABLE)).isEqualTo('C');
        assertThat(converter.convertToDatabaseColumn(ItemCategoryEnum.MAGIC_STONE)).isEqualTo('M');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('W')).isEqualTo(ItemCategoryEnum.WEAPON);
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(ItemCategoryEnum.ARMOR);
        assertThat(converter.convertToEntityAttribute('C')).isEqualTo(ItemCategoryEnum.CONSUMABLE);
        assertThat(converter.convertToEntityAttribute('M')).isEqualTo(ItemCategoryEnum.MAGIC_STONE);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('w')).isEqualTo(ItemCategoryEnum.WEAPON);
        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(ItemCategoryEnum.ARMOR);
        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(ItemCategoryEnum.CONSUMABLE);
        assertThat(converter.convertToEntityAttribute('m')).isEqualTo(ItemCategoryEnum.MAGIC_STONE);
    }

    @Test
    void can_convert_null(){
        assertThat(converter.convertToDatabaseColumn(null)).isNull();
        assertThat(converter.convertToEntityAttribute(null)).isNull();
    }

    @Test
    void cannot_convert_unknown_value(){
        assertThatThrownBy(() -> converter.convertToEntityAttribute('X'))
                .isInstanceOf(DataQualityException.class)
                .hasMessageContaining("ItemCategoryEnum");
    }
}
