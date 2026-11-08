package at.rupymark.huntermanagement.persistance.exceptions;

public class DataQualityException extends RuntimeException {
    private DataQualityException(String message) {
        super(message);
    }

    public static DataQualityException forUnknownEnumValue(Class<? extends Enum> enumClass, Character value) {
        String message = "Detected an unsupported and unknown value '%s' for enum of type '%s'!"
                .formatted(value, enumClass.getSimpleName());
        return new DataQualityException(message);
    }
}
