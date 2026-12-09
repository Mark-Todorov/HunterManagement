package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class HunterClassEnumConverterTest {

    private final HunterClassEnumConverter converter = new HunterClassEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(HunterClassEnum.DPS)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(HunterClassEnum.TANK)).isEqualTo('T');
        assertThat(converter.convertToDatabaseColumn(HunterClassEnum.SUPPORT)).isEqualTo('S');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(HunterClassEnum.DPS);
        assertThat(converter.convertToEntityAttribute('T')).isEqualTo(HunterClassEnum.TANK);
        assertThat(converter.convertToEntityAttribute('S')).isEqualTo(HunterClassEnum.SUPPORT);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(HunterClassEnum.DPS);
        assertThat(converter.convertToEntityAttribute('t')).isEqualTo(HunterClassEnum.TANK);
        assertThat(converter.convertToEntityAttribute('s')).isEqualTo(HunterClassEnum.SUPPORT);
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
                .hasMessageContaining("HunterClassEnum");
    }
}
