public class Driver {

    int id;
    String name;
    int activeOrders;

    public Driver(int id, String name) {
        this.id = id;
        this.name = name;
        this.activeOrders = 0;
    }

    public String toString() {
        return id + " | " + name + " | Active Orders: " + activeOrders;
    }
}