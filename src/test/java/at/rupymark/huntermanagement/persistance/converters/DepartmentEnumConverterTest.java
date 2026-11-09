package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.enums.DepartmentEnum;
import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DepartmentEnumConverterTest {

    private final DepartmentEnumConverter converter = new DepartmentEnumConverter();

    @Test
    void can_converter_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(DepartmentEnum.REGISTRATION)).isEqualTo('R');
        assertThat(converter.convertToDatabaseColumn(DepartmentEnum.GATE_SURVEILLANCE)).isEqualTo('G');
    }

    @Test
    void can_converter_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('R')).isEqualTo(DepartmentEnum.REGISTRATION);

        assertThat(converter.convertToEntityAttribute('g')).isEqualTo(DepartmentEnum.GATE_SURVEILLANCE);
    }
}
