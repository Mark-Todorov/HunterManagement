package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.enums.RankEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RankEnumConverterTest {

    private final RankEnumConverter converter = new RankEnumConverter();

    @Test
    void can_converter_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(RankEnum.F)).isEqualTo('F');

        assertThat(converter.convertToDatabaseColumn(RankEnum.S)).isEqualTo('S');
    }

    @Test
    void can_converter_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(RankEnum.A);

        assertThat(converter.convertToEntityAttribute('s')).isEqualTo(RankEnum.S);
    }


}
