package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class SkillCategoryEnumConverterTest {

    private final SkillCategoryEnumConverter converter = new SkillCategoryEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.ATTACK)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.DEFENSE)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.BUFF)).isEqualTo('B');
        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.HEALING)).isEqualTo('H');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(SkillCategoryEnum.ATTACK);
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(SkillCategoryEnum.DEFENSE);
        assertThat(converter.convertToEntityAttribute('B')).isEqualTo(SkillCategoryEnum.BUFF);
        assertThat(converter.convertToEntityAttribute('H')).isEqualTo(SkillCategoryEnum.HEALING);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(SkillCategoryEnum.ATTACK);
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(SkillCategoryEnum.DEFENSE);
        assertThat(converter.convertToEntityAttribute('b')).isEqualTo(SkillCategoryEnum.BUFF);
        assertThat(converter.convertToEntityAttribute('h')).isEqualTo(SkillCategoryEnum.HEALING);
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
                .hasMessageContaining("SkillCategoryEnum");
    }
}
