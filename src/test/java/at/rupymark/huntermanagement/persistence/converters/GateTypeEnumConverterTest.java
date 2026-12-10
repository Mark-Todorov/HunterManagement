package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.GateTypeEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class GateTypeEnumConverterTest {

    private final GateTypeEnumConverter converter = new GateTypeEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(GateTypeEnum.NORMAL)).isEqualTo('N');
        assertThat(converter.convertToDatabaseColumn(GateTypeEnum.RED_GATE)).isEqualTo('R');
        assertThat(converter.convertToDatabaseColumn(GateTypeEnum.DOUBLE_DUNGEON)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(GateTypeEnum.MAZE)).isEqualTo('M');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('N')).isEqualTo(GateTypeEnum.NORMAL);
        assertThat(converter.convertToEntityAttribute('R')).isEqualTo(GateTypeEnum.RED_GATE);
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(GateTypeEnum.DOUBLE_DUNGEON);
        assertThat(converter.convertToEntityAttribute('M')).isEqualTo(GateTypeEnum.MAZE);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('n')).isEqualTo(GateTypeEnum.NORMAL);
        assertThat(converter.convertToEntityAttribute('r')).isEqualTo(GateTypeEnum.RED_GATE);
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(GateTypeEnum.DOUBLE_DUNGEON);
        assertThat(converter.convertToEntityAttribute('m')).isEqualTo(GateTypeEnum.MAZE);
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
                .hasMessageContaining("GateTypeEnum");
    }
}
