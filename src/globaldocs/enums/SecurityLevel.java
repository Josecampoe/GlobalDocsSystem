package globaldocs.enums;

public enum SecurityLevel {
    LOW("Low", 1),
    MEDIUM("Medium", 2),
    HIGH("High", 3),
    CRITICAL("Critical - AES-256", 4);

    private final String displayName;
    private final int level;

    SecurityLevel(String displayName, int level) {
        this.displayName = displayName;
        this.level = level;
    }

    public String getDisplayName() { return displayName; }
    public int getLevel() { return level; }
}