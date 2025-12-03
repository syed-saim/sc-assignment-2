package assignment2;

public class DiscountService {

    private static final double REGULAR_BILL_DISCOUNT = 10.0;
    private static final double PREMIUM_BILL_DISCOUNT = 2.0;
    private static final double VIP_BILL_DISCOUNT = 1.0;

    private static final double REGULAR_ORDER_DISCOUNT = 5.0;
    private static final double PREMIUM_ORDER_SURCHARGE = 5.0;

    public double applyBillDiscount(UserType userType, double bill) {
        return switch (userType) {
            case REGULAR -> bill - REGULAR_BILL_DISCOUNT;
            case PREMIUM -> bill - PREMIUM_BILL_DISCOUNT;
            case VIP -> bill - VIP_BILL_DISCOUNT;
        };
    }

    public double adjustOrderTotalForUserType(UserType userType, double total) {
        return switch (userType) {
            case REGULAR -> total - REGULAR_ORDER_DISCOUNT;
            case PREMIUM -> total + PREMIUM_ORDER_SURCHARGE;
            case VIP -> total;
        };
    }
}