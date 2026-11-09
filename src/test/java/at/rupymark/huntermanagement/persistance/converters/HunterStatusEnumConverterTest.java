package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import at.rupymark.huntermanagement.domain.enums.HunterStatusEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HunterStatusEnumConverterTest {

    private final  HunterStatusEnumConverter converter = new  HunterStatusEnumConverter();

    @Test
    void can_converter_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.ACTIVE)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(HunterStatusEnum.RETIRED)).isEqualTo('R');
    }

    @Test
    void can_converter_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(HunterStatusEnum.ACTIVE);

        assertThat(converter.convertToEntityAttribute('r')).isEqualTo(HunterStatusEnum.RETIRED);
    }
}
