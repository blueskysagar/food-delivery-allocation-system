import java.util.ArrayList;

public class DeliverySystem {

    ArrayList<Driver> drivers = new ArrayList<>();
    ArrayList<Order> orders = new ArrayList<>();

    // add driver
    void addDriver(Driver d) {
        drivers.add(d);
    }

    // find best driver
    Driver findBestDriver() {

        Driver best = null;

        for (Driver d : drivers) {

            if (d.activeOrders < 2) {

                if (best == null || d.activeOrders < best.activeOrders) {
                    best = d;
                }
            }
        }

        return best;
    }

    // assign order
    void assignOrder(Order order) {

        Driver d = findBestDriver();

        if (d != null) {

            d.activeOrders++;
            order.status = "ASSIGNED";

            System.out.println("Order " + order.orderId +
                    " assigned to " + d.name);

        } else {

            order.status = "WAITING";

            System.out.println("No driver available for order " + order.orderId);
        }

        orders.add(order);
    }

    // display all data
    void showSystemState() {

        System.out.println("\n--- DRIVERS ---");
        for (Driver d : drivers) {
            System.out.println(d);
        }

        System.out.println("\n--- ORDERS ---");
        for (Order o : orders) {
            System.out.println(o);
        }
    }
}