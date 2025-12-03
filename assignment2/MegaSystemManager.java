package assignment2;

import java.io.FileWriter;
import java.io.IOException;

public class MegaSystemManager {

    private static final String ORDER_DATA_FILE = "order_data.txt";
    private static final String LOG_FILE = "logs.txt";
    private static final String SETTINGS_FILE = "settings.conf";

    private final DiscountService discountService;
    private final ShippingService shippingService;
    private final LogManager logManager;
    private final SettingsLoader settingsLoader;
    private final NotificationService notificationService;
    private final ReportPrinter reportPrinter;

    private Settings settings;

    public MegaSystemManager() {
        this.discountService = new DiscountService();
        this.shippingService = new ShippingService();
        this.logManager = new LogManager();
        this.settingsLoader = new SettingsLoader(SETTINGS_FILE);
        this.notificationService = new NotificationService();
        this.reportPrinter = new ReportPrinter();
    }

    public void loadSettings() {
        try {
            this.settings = settingsLoader.loadSettings();
        } catch (IOException e) {
            System.out.println("Settings not loaded, using defaults.");
            this.settings = new Settings(UserType.REGULAR, PaymentType.CASH);
        }
    }

    public void processOrder(Order order) {
        System.out.println("Processing order...");
        logManager.logStart(order.getUserName());

        double total = calculateOrderTotal(order);

        try {
            saveOrderToFile(order, total);
        } catch (IOException e) {
            System.out.println("Write error");
        }

        reportPrinter.printOrderReport(order, total, settings.getPaymentType());
        reportPrinter.printOrderSummary(order, total);

        logManager.logEnd(order.getUserName());
    }

    public double calculateDiscountedTotal(double bill) {
        return discountService.applyBillDiscount(settings.getUserType(), bill);
    }

    public int calculateShippingCost(int distance) {
        return shippingService.calculateShippingCost(distance);
    }

    public void printUser(String name, int age) {
        System.out.println("User: " + name);
        System.out.println("Age: " + age);
    }

    public void exportLogs() {
        try {
            logManager.exportToFile(LOG_FILE);
        } catch (IOException e) {
            System.out.println("Log export error");
        }
    }

    public void notifyUser(String userName, String message) {
        notificationService.notifyUser(userName, message);
    }

    private double calculateOrderTotal(Order order) {
        if (order.getQuantity() <= 0 || order.getUnitPrice() <= 0) {
            System.out.println("Invalid quantity or price");
        }

        int effectiveQuantity = order.getQuantity();
        if (order.isUrgent()) {
            effectiveQuantity = effectiveQuantity + 1; // small urgent bonus
        }

        double baseA = 10.0;
        double baseB = 20.0;

        double total = effectiveQuantity * order.getUnitPrice() + baseA + baseB;
        total = discountService.adjustOrderTotalForUserType(settings.getUserType(), total);

        return total;
    }

    private void saveOrderToFile(Order order, double total) throws IOException {
        try (FileWriter fw = new FileWriter(ORDER_DATA_FILE, true)) {
            fw.write("U:" + order.getUserName()
                    + " P:" + order.getProductId()
                    + " T:" + total
                    + System.lineSeparator());
        }
    }
}