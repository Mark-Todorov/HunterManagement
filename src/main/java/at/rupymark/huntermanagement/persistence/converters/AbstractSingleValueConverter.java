package at.rupymark.huntermanagement.persistence.converters;


import at.rupymark.huntermanagement.domain.richtypes.SingleValue;
import jakarta.persistence.AttributeConverter;

import java.util.function.Function;

public abstract class AbstractSingleValueConverter<RICH_TYPE extends SingleValue<DB_TYPE>, DB_TYPE>
    implements AttributeConverter<RICH_TYPE, DB_TYPE> {

    private final Function<DB_TYPE, RICH_TYPE> constructor;

    protected AbstractSingleValueConverter(Function<DB_TYPE, RICH_TYPE> constructor) {
        this.constructor = constructor;
    }

    @Override
    public final DB_TYPE convertToDatabaseColumn(RICH_TYPE attribute) {
        return (attribute == null) ? null : attribute.value();
    }

    @Override
    public final RICH_TYPE convertToEntityAttribute(DB_TYPE dbData) {
        return (dbData == null) ? null : constructor.apply(dbData);
    }
}
