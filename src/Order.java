import java.time.LocalDate;

public class Order {
    private int id;
    private int customerId;
    private LocalDate orderDate;
    private double totalAmount;

    public Order(int customerId, double totalAmount) {
        this.customerId = customerId;
        this.orderDate = LocalDate.now();
        this.totalAmount = totalAmount;
    }

    public Order(int id, int customerId, LocalDate orderDate, double totalAmount) {
        this.id = id;
        this.customerId = customerId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Khách hàng ID: %-4d | Ngày: %s | Tổng tiền: %.0f VND",
                id, customerId, orderDate, totalAmount);
    }
}