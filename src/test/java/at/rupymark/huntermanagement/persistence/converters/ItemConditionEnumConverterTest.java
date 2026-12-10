package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.ItemConditionEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ItemConditionEnumConverterTest {

    private final ItemConditionEnumConverter converter = new ItemConditionEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(ItemConditionEnum.NEW)).isEqualTo('N');
        assertThat(converter.convertToDatabaseColumn(ItemConditionEnum.USED)).isEqualTo('U');
        assertThat(converter.convertToDatabaseColumn(ItemConditionEnum.DAMAGED)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(ItemConditionEnum.BROKEN)).isEqualTo('B');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('N')).isEqualTo(ItemConditionEnum.NEW);
        assertThat(converter.convertToEntityAttribute('U')).isEqualTo(ItemConditionEnum.USED);
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(ItemConditionEnum.DAMAGED);
        assertThat(converter.convertToEntityAttribute('B')).isEqualTo(ItemConditionEnum.BROKEN);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('n')).isEqualTo(ItemConditionEnum.NEW);
        assertThat(converter.convertToEntityAttribute('u')).isEqualTo(ItemConditionEnum.USED);
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(ItemConditionEnum.DAMAGED);
        assertThat(converter.convertToEntityAttribute('b')).isEqualTo(ItemConditionEnum.BROKEN);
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
                .hasMessageContaining("ItemConditionEnum");
    }
}
