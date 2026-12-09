package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.enums.RankEnum;
import at.rupymark.huntermanagement.persistence.exceptions.DataQualityException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RankEnumConverterTest {

    private final RankEnumConverter converter = new RankEnumConverter();

    @Test
    void can_convert_to_database_column(){
        assertThat(converter.convertToDatabaseColumn(RankEnum.F)).isEqualTo('F');
        assertThat(converter.convertToDatabaseColumn(RankEnum.E)).isEqualTo('E');
        assertThat(converter.convertToDatabaseColumn(RankEnum.D)).isEqualTo('D');
        assertThat(converter.convertToDatabaseColumn(RankEnum.C)).isEqualTo('C');
        assertThat(converter.convertToDatabaseColumn(RankEnum.B)).isEqualTo('B');
        assertThat(converter.convertToDatabaseColumn(RankEnum.A)).isEqualTo('A');
        assertThat(converter.convertToDatabaseColumn(RankEnum.S)).isEqualTo('S');
    }

    @Test
    void can_convert_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('F')).isEqualTo(RankEnum.F);
        assertThat(converter.convertToEntityAttribute('E')).isEqualTo(RankEnum.E);
        assertThat(converter.convertToEntityAttribute('D')).isEqualTo(RankEnum.D);
        assertThat(converter.convertToEntityAttribute('C')).isEqualTo(RankEnum.C);
        assertThat(converter.convertToEntityAttribute('B')).isEqualTo(RankEnum.B);
        assertThat(converter.convertToEntityAttribute('A')).isEqualTo(RankEnum.A);
        assertThat(converter.convertToEntityAttribute('S')).isEqualTo(RankEnum.S);
    }

    @Test
    void can_convert_lowercase_to_entity_attribute(){
        assertThat(converter.convertToEntityAttribute('f')).isEqualTo(RankEnum.F);
        assertThat(converter.convertToEntityAttribute('e')).isEqualTo(RankEnum.E);
        assertThat(converter.convertToEntityAttribute('d')).isEqualTo(RankEnum.D);
        assertThat(converter.convertToEntityAttribute('c')).isEqualTo(RankEnum.C);
        assertThat(converter.convertToEntityAttribute('b')).isEqualTo(RankEnum.B);
        assertThat(converter.convertToEntityAttribute('a')).isEqualTo(RankEnum.A);
        assertThat(converter.convertToEntityAttribute('s')).isEqualTo(RankEnum.S);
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
                .hasMessageContaining("RankEnum");
    }
}
