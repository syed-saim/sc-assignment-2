package assignment2;


public class ShippingService {

    private static final int SHORT_DISTANCE_KM = 10;
    private static final int MEDIUM_DISTANCE_KM = 50;
    private static final int LONG_DISTANCE_KM = 100;

    private static final int SHORT_DISTANCE_COST = 50;
    private static final int MEDIUM_DISTANCE_COST = 100;
    private static final int LONG_DISTANCE_COST = 150;
    private static final int VERY_LONG_DISTANCE_COST = 200;

    public int calculateShippingCost(int distance) {
        if (distance < SHORT_DISTANCE_KM) {
            return SHORT_DISTANCE_COST;
        }
        if (distance < MEDIUM_DISTANCE_KM) {
            return MEDIUM_DISTANCE_COST;
        }
        if (distance < LONG_DISTANCE_KM) {
            return LONG_DISTANCE_COST;
        }
        return VERY_LONG_DISTANCE_COST;
    }
}