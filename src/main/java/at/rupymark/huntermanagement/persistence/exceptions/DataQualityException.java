package at.rupymark.huntermanagement.persistence.exceptions;

public class DataQualityException extends RuntimeException {
    private DataQualityException(String message) {
        super(message);
    }

    public static final String MSG_UNKOWN_VALUE = "Detected an unsupported and unknown value '%s' for enum of type '%s'!";

    public static DataQualityException forUnknownEnumValue(Class<? extends Enum> enumClass, Character value) {
        String message = MSG_UNKOWN_VALUE.formatted(value, enumClass.getSimpleName());
        return new DataQualityException(message);
    }
}
