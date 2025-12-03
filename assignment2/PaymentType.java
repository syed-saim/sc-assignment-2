package assignment2;

public enum PaymentType {
    CASH,
    CARD,
    BANK,
    OTHER;

    public static PaymentType fromString(String value) {
        if (value == null) {
            return OTHER;
        }
        return switch (value.toUpperCase()) {
            case "CASH" -> CASH;
            case "CARD" -> CARD;
            case "BANK" -> BANK;
            default -> OTHER;
        };
    }
}