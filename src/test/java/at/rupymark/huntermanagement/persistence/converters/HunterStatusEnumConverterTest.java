package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.HunterStatusEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class HunterStatusEnumConverterTest {

    private final HunterStatusEnumConverter converter = new HunterStatusEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.ACTIVE)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.INJURED)).isEqualTo('I');
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.RETIRED)).isEqualTo('R');
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.DECEASED)).isEqualTo('D');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(HunterStatusEnum.ACTIVE);
        assertThat(converter.convertToEntityAttribute('I')).isEqualTo(HunterStatusEnum.INJURED);
        assertThat(converter.convertToEntityAttribute('R')).isEqualTo(HunterStatusEnum.RETIRED);
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(HunterStatusEnum.DECEASED);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(HunterStatusEnum.ACTIVE);
        assertThat(converter.convertToEntityAttribute('i')).isEqualTo(HunterStatusEnum.INJURED);
        assertThat(converter.convertToEntityAttribute('r')).isEqualTo(HunterStatusEnum.RETIRED);
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(HunterStatusEnum.DECEASED);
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
                .hasMessageContaining("HunterStatusEnum");
    }
}
