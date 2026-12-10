package at.rupymark.huntermanagement.persistence.converters;

import at.rupymark.huntermanagement.domain.richtypes.common.Money;
import jakarta.persistence.Converter;

import java.math.BigDecimal;

@Converter(autoApply = true)
public class MoneyConverter extends
        AbstractSingleValueConverter<Money, BigDecimal>{
    public MoneyConverter() {
        super(Money::new);
    }
}
