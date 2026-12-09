package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.DepartmentEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DepartmentEnumConverterTest {

    private final DepartmentEnumConverter converter = new DepartmentEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(DepartmentEnum.REGISTRATION)).isEqualTo('R');
        assertThat(converter.convertToDatabaseColumn(DepartmentEnum.GATE_SURVEILLANCE)).isEqualTo('G');
        assertThat(converter.convertToDatabaseColumn(DepartmentEnum.RAID_COORDINATION)).isEqualTo('C');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('R')).isEqualTo(DepartmentEnum.REGISTRATION);
        assertThat(converter.convertToEntityAttribute('G')).isEqualTo(DepartmentEnum.GATE_SURVEILLANCE);
        assertThat(converter.convertToEntityAttribute('C')).isEqualTo(DepartmentEnum.RAID_COORDINATION);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('r')).isEqualTo(DepartmentEnum.REGISTRATION);
        assertThat(converter.convertToEntityAttribute('g')).isEqualTo(DepartmentEnum.GATE_SURVEILLANCE);
        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(DepartmentEnum.RAID_COORDINATION);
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
                .hasMessageContaining("DepartmentEnum");
    }
}
