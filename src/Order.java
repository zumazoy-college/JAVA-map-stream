import java.time.LocalDate;

public class Order {
    private final int orderId;
    private final String customerName;
    private final double amount;
    private final LocalDate orderDate;
    private final String status;

    public Order(int orderId, String customerName, double totalAmount, LocalDate orderDate, String status) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = totalAmount;
        this.orderDate = orderDate;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public String getStatus() {
        return status;
    }
}