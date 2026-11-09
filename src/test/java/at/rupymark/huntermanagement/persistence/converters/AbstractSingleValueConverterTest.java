package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.SingleValue;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AbstractSingleValueConverterTest {

    record TestRichType(String value) implements SingleValue<String> {}

    static class TestRichTypeConverter extends AbstractSingleValueConverter<TestRichType, String> {
        TestRichTypeConverter() {
            super(TestRichType::new);
        }
    }

    private final TestRichTypeConverter converter = new TestRichTypeConverter();

    @Test
    void can_convert_null_value() {
        assertThat(converter.convertToDatabaseColumn(null)).isNull();
        assertThat(converter.convertToEntityAttribute(null)).isNull();
    }

    @Test
    void can_convert_non_null_value() {
        var dbValue = "test";
        var richType = new TestRichType("test");

        assertThat(converter.convertToDatabaseColumn(richType)).isEqualTo(dbValue);
        assertThat(converter.convertToEntityAttribute(dbValue)).isEqualTo(richType);
    }
}
