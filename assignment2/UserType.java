package assignment2;




public enum UserType {
    REGULAR(1),
    PREMIUM(2),
    VIP(3);

    private final int code;

    UserType(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static UserType fromCode(int code) {
        return switch (code) {
            case 1 -> REGULAR;
            case 2 -> PREMIUM;
            case 3 -> VIP;
            default -> REGULAR;
        };
    }
}