package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.SkillCategoryEnum;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SkillCategoryEnumConverterTest {

    private final SkillCategoryEnumConverter converter = new  SkillCategoryEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.ATTACK)).isEqualTo('A');

        assertThat(converter.convertToDatabaseColumn(SkillCategoryEnum.BUFF)).isEqualTo('B');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('B')).isEqualTo(SkillCategoryEnum.BUFF);

        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(SkillCategoryEnum.ATTACK);
    }

}
