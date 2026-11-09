package at.rupymark.huntermanagement.domain.richtypes;

public record MonsterDescription(String value) {

    public static final int MAX_LENGTH = 4096;

    public MonsterDescription {
        if (value == null || value.trim().length() == 0)
            throw new IllegalArgumentException("MonsterDescription value must not be null or empty!");
        if (value.length() > MAX_LENGTH)
            throw new IllegalArgumentException("MonsterDescription length must not exceed %d characters!"
                    .formatted(MAX_LENGTH));
    }
}
