package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.SkillMasteryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class SkillMasteryEnumConverterTest {

    private final SkillMasteryEnumConverter converter = new SkillMasteryEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(SkillMasteryEnum.NOVICE)).isEqualTo('N');
        assertThat(converter.convertToDatabaseColumn(SkillMasteryEnum.ADVANCED)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(SkillMasteryEnum.EXPERT)).isEqualTo('E');
        assertThat(converter.convertToDatabaseColumn(SkillMasteryEnum.MASTER)).isEqualTo('M');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('N')).isEqualTo(SkillMasteryEnum.NOVICE);
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(SkillMasteryEnum.ADVANCED);
        assertThat(converter.convertToEntityAttribute('E')).isEqualTo(SkillMasteryEnum.EXPERT);
        assertThat(converter.convertToEntityAttribute('M')).isEqualTo(SkillMasteryEnum.MASTER);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('n')).isEqualTo(SkillMasteryEnum.NOVICE);
        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(SkillMasteryEnum.ADVANCED);
        assertThat(converter.convertToEntityAttribute('e')).isEqualTo(SkillMasteryEnum.EXPERT);
        assertThat(converter.convertToEntityAttribute('m')).isEqualTo(SkillMasteryEnum.MASTER);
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
                .hasMessageContaining("SkillMasteryEnum");
    }
}
