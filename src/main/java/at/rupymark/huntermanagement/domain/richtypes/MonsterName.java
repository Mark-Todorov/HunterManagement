package at.rupymark.huntermanagement.domain.richtypes;

public record MonsterName(String value) {

    public static final int MAX_LENGTH = 64;

    public MonsterName {
        if(value == null || value.trim().length() == 0)
            throw new IllegalArgumentException("MonsterName value must not be null or empty!");
        if(value.length() > MAX_LENGTH)
            throw new IllegalArgumentException("MonsterName length must not exceed %d characters!".formatted(MAX_LENGTH));
    }
}
