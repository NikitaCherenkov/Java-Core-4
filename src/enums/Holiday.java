package enums;

public enum Holiday {
    NONE("Нет праздника"),
    NEW_YEAR("Новый Год"),
    WOMENS_DAY("8 Марта"),
    MENS_DAY("23 Февраля");

    private final String description;

    Holiday(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}