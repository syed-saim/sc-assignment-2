package assignment2;

import java.time.LocalDate;

class main {

    public static void main(String[] args) {

        MegaSystemManager manager = new MegaSystemManager();

        manager.loadSettings();

        Order order = new Order(
                "Ali",
                101,
                2,
                999.99,
                "Karachi",
                true,
                "Handle carefully",
                LocalDate.of(2025, 11, 12)
        );

        manager.processOrder(order);

        double discounted = manager.calculateDiscountedTotal(5000);
        System.out.println("Discounted total: " + discounted);

        int shipping = manager.calculateShippingCost(35);
        System.out.println("Shipping cost: " + shipping);

        manager.printUser("Ali", 25);

        manager.exportLogs();

        manager.notifyUser("Ali", "Your order has been processed successfully!");
    }
}
