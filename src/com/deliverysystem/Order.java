public class Order {

    int orderId;
    String customerName;
    String status;

    public Order(int orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.status = "PLACED";
    }

    public String toString() {
        return orderId + " | " + customerName + " | " + status;
    }
}