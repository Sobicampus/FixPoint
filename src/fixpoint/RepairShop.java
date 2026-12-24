package fixpoint;

import java.util.ArrayList;
import java.util.List;

/** Holds the shop's data and checks logins. */
public class RepairShop {
    // LKR 500 + (last ID digit 4 x 50)
    public static final int INSPECTION_FEE = 700;

    private final List<RepairService> services = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<RepairJob> jobs = new ArrayList<>();

    public RepairShop() {
        services.add(new RepairService("Screen replacement", 15000, 2));
        services.add(new RepairService("Battery replacement", 6500, 1));
        services.add(new RepairService("Charging port repair", 4500, 2));
        services.add(new RepairService("Software reinstallation", 3000, 1));
        services.add(new RepairService("Camera repair", 9000, 3));
        services.add(new RepairService("Speaker repair", 3500, 2));
        services.add(new RepairService("Water damage treatment", 12000, 5));
        services.add(new RepairService("Back glass replacement", 7500, 3));

        customers.add(new Customer("nimal", "nimal123", "Nimal Perera"));
        customers.add(new Customer("fathima", "fathima123", "Fathima Rizna"));
        customers.add(new Customer("kavin", "kavin123", "Kavin Raj"));
    }

    public List<RepairService> getServices() { return services; }
    public List<RepairJob> getJobs() { return jobs; }

    public boolean isAdmin(String username, String password) {
        return username.equals("admin") && password.equals("admin123");
    }

    public Customer findCustomer(String username, String password) {
        for (Customer c : customers) {
            if (c.getUsername().equals(username) && c.checkPassword(password)) {
                return c;
            }
        }
        return null;
    }
}