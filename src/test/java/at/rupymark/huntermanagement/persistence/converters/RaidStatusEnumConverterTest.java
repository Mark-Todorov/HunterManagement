package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.RaidStatusEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RaidStatusEnumConverterTest {

    private final RaidStatusEnumConverter converter = new RaidStatusEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.PLANNED)).isEqualTo('P');
        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.IN_PROGRESS)).isEqualTo('I');
        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.COMPLETED)).isEqualTo('C');
        assertThat(converter.convertToDatabaseColumn(RaidStatusEnum.FAILED)).isEqualTo('F');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('P')).isEqualTo(RaidStatusEnum.PLANNED);
        assertThat(converter.convertToEntityAttribute('I')).isEqualTo(RaidStatusEnum.IN_PROGRESS);
        assertThat(converter.convertToEntityAttribute('C')).isEqualTo(RaidStatusEnum.COMPLETED);
        assertThat(converter.convertToEntityAttribute('F')).isEqualTo(RaidStatusEnum.FAILED);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('p')).isEqualTo(RaidStatusEnum.PLANNED);
        assertThat(converter.convertToEntityAttribute('i')).isEqualTo(RaidStatusEnum.IN_PROGRESS);
        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(RaidStatusEnum.COMPLETED);
        assertThat(converter.convertToEntityAttribute('f')).isEqualTo(RaidStatusEnum.FAILED);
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
                .hasMessageContaining("RaidStatusEnum");
    }
}
