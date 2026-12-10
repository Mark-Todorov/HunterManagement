package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.DungeonStatusEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DungeonStatusEnumConverterTest {

    private final DungeonStatusEnumConverter converter = new DungeonStatusEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(DungeonStatusEnum.OPEN)).isEqualTo('O');
        assertThat(converter.convertToDatabaseColumn(DungeonStatusEnum.CLOSED)).isEqualTo('C');
        assertThat(converter.convertToDatabaseColumn(DungeonStatusEnum.CLEARED)).isEqualTo('L');
        assertThat(converter.convertToDatabaseColumn(DungeonStatusEnum.BREAK)).isEqualTo('B');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('O')).isEqualTo(DungeonStatusEnum.OPEN);
        assertThat(converter.convertToEntityAttribute('C')).isEqualTo(DungeonStatusEnum.CLOSED);
        assertThat(converter.convertToEntityAttribute('L')).isEqualTo(DungeonStatusEnum.CLEARED);
        assertThat(converter.convertToEntityAttribute('B')).isEqualTo(DungeonStatusEnum.BREAK);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('o')).isEqualTo(DungeonStatusEnum.OPEN);
        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(DungeonStatusEnum.CLOSED);
        assertThat(converter.convertToEntityAttribute('l')).isEqualTo(DungeonStatusEnum.CLEARED);
        assertThat(converter.convertToEntityAttribute('b')).isEqualTo(DungeonStatusEnum.BREAK);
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
                .hasMessageContaining("DungeonStatusEnum");
    }
}
