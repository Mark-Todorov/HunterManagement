package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HunterClassEnumConverterTest {

    private final HunterClassEnumConverter converter = new HunterClassEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(HunterClassEnum.DPS)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(HunterClassEnum.SUPPORT)).isEqualTo('S');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(HunterClassEnum.DPS);

        assertThat(converter.convertToEntityAttribute('s')).isEqualTo(HunterClassEnum.SUPPORT);
    }
}
