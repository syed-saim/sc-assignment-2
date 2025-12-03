package assignment2;

public class ReportPrinter {

    public void printOrderReport(Order order, double total, PaymentType paymentType) {
        System.out.println("----- ORDER REPORT -----");
        System.out.println("User: " + order.getUserName());
        System.out.println("Product: " + order.getProductId());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Address: " + order.getAddress());
        System.out.println("Notes: " + order.getNotes());
        System.out.println("Payment Type: " + paymentType);
        System.out.println("Total: " + total);
        System.out.println("Date: " + order.getOrderDate());
    }

    public void printOrderSummary(Order order, double total) {
        System.out.println("----- ORDER SUMMARY -----");
        System.out.println("User: " + order.getUserName());
        System.out.println("Total: " + total);
    }
}