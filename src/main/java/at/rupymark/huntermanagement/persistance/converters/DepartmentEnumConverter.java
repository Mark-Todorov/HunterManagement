package at.rupymark.huntermanagement.persistance.converters;

import at.rupymark.huntermanagement.domain.enums.DepartmentEnum;
import at.rupymark.huntermanagement.domain.enums.HunterClassEnum;
import at.rupymark.huntermanagement.domain.enums.HunterStatusEnum;
import at.rupymark.huntermanagement.persistance.exceptions.DataQualityException;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class DepartmentEnumConverter implements AttributeConverter<DepartmentEnum, Character> {

    @Override
    public Character convertToDatabaseColumn(DepartmentEnum attribute) {
        return switch (attribute) {
            case null -> null;
            case REGISTRATION -> 'R';
            case GATE_SURVEILLANCE ->'G';
            case RAID_COORDINATION -> 'C';
        };
    }

    @Override
    public DepartmentEnum convertToEntityAttribute(Character c) {
        return switch (c) {
            case null -> null;
            case 'R', 'r' -> DepartmentEnum.REGISTRATION;
            case 'G', 'g' -> DepartmentEnum.GATE_SURVEILLANCE;
            case 'C', 'c'-> DepartmentEnum.RAID_COORDINATION;
            default -> throw DataQualityException.forUnknownEnumValue(DepartmentEnum.class, c);
        };
    }
}
