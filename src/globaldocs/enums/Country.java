package globaldocs.enums;

public enum Country {
    COLOMBIA("Colombia", "🇨🇴"),
    MEXICO("Mexico", "🇲🇽"),
    ARGENTINA("Argentina", "🇦🇷"),
    CHILE("Chile", "🇨🇱");

    private final String displayName;
    private final String flag;

    Country(String displayName, String flag) {
        this.displayName = displayName;
        this.flag = flag;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getFlag() {
        return flag;
    }
}
