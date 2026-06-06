public class main {

    public static void main(String[] args) {

        DeliverySystem system = new DeliverySystem();

        // create drivers
        system.addDriver(new Driver(1, "Ram"));
        system.addDriver(new Driver(2, "Sita"));
        system.addDriver(new Driver(3, "Hari"));

        // create orders
        system.assignOrder(new Order(101, "Aman"));
        system.assignOrder(new Order(102, "Riya"));
        system.assignOrder(new Order(103, "John"));
        system.assignOrder(new Order(104, "Sara"));
        system.assignOrder(new Order(105, "David"));

        // show final system state
        system.showSystemState();
    }
}