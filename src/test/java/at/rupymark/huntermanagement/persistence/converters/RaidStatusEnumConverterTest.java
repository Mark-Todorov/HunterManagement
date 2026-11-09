package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.RaidStatusEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RaidStatusEnumConverterTest {

    private final RaidStatusEnumConverter converter = new  RaidStatusEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.PLANNED)).isEqualTo('P');

        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.COMPLETED)).isEqualTo('C');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('P')).isEqualTo(RaidStatusEnum.PLANNED);

        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(RaidStatusEnum.COMPLETED);
    }

}
