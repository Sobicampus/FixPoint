package fixpoint;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final RepairShop shop = new RepairShop();
    private static int failedLogins = 0;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== FixPoint Mobile Care ===");
            System.out.println("1. Admin login");
            System.out.println("2. Customer login");
            System.out.println("0. Exit");

            switch (ask("Choice: ")) {
                case "1" -> adminLogin();
                case "2" -> customerLogin();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    /**
     * Repeats the question until a number in range is typed.
     */
    private static int askNumber(String prompt, int min, int max) {
        while (true) {
            try {
                int number = Integer.parseInt(ask(prompt));
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, so ask again
            }
            System.out.println("Enter a number from " + min + " to " + max + ".");
        }
    }

    private static String askName() {
        String name = ask("Service name: ");
        // needs at least one letter, and no commas or other symbols
        while (!name.matches("(?=.*[A-Za-z])[A-Za-z0-9 ()&/-]+")) {
            name = ask("Use letters, not commas. Service name: ");
        }
        return name;
    }

    /**
     * Closes the program after three wrong logins.
     */
    private static void loginFailed() {
        failedLogins++;
        System.out.println("Wrong username or password.");
        if (failedLogins >= 3) {
            System.out.println("Too many wrong attempts. Closing.");
            System.exit(0);
        }
    }

    private static void adminLogin() {
        String username = ask("Username: ");
        String password = ask("Password: ");
        if (shop.isAdmin(username, password)) {
            System.out.println("Welcome, Admin!");
            failedLogins = 0;
            adminMenu();
        } else {
            loginFailed();
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View services");
            System.out.println("2. Add service");
            System.out.println("3. Edit service");
            System.out.println("4. Remove service");
            System.out.println("5. View all jobs");
            System.out.println("6. Search and update job");
            System.out.println("0. Log out");

            switch (ask("Choice: ")) {
                case "1" -> showServices();
                case "2" -> addService();
                case "3" -> editService();
                case "4" -> removeService();
                case "5" -> new JobMenu(input, shop).viewAll();
                case "6" -> new JobMenu(input, shop).searchAndUpdate();
                case "0" -> {
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addService() {
        String name = askName();
        int charge = askNumber("Charge (LKR): ", 1, 1000000);
        int days = askNumber("Estimated days: ", 1, 60);
        shop.getServices().add(new RepairService(name, charge, days));
        System.out.println("Service added.");
    }

    private static void editService() {
        List<RepairService> services = shop.getServices();
        if (services.isEmpty()) {
            System.out.println("There are no services.");
            return;
        }
        showServices();
        int number = askNumber("Service number to edit: ", 1, services.size());
        RepairService service = services.get(number - 1);
        service.setName(askName());
        service.setCharge(askNumber("Charge (LKR): ", 1, 1000000));
        service.setEstimatedDays(askNumber("Estimated days: ", 1, 60));
        System.out.println("Service updated.");
    }

    private static void removeService() {
        List<RepairService> services = shop.getServices();
        if (services.isEmpty()) {
            System.out.println("There are no services.");
            return;
        }
        showServices();
        int number = askNumber("Service number to remove: ", 1, services.size());
        services.remove(number - 1);
        System.out.println("Service removed.");
    }

    private static void customerLogin() {
        String username = ask("Username: ");
        String password = ask("Password: ");
        Customer customer = shop.findCustomer(username, password);
        if (customer != null) {
            System.out.println("Welcome, " + customer.getName() + "!");
            failedLogins = 0;
            new CustomerMenu(input, shop, customer).run();

        } else {
            loginFailed();
        }
    }

    private static void showServices() {
        List<RepairService> services = shop.getServices();
        for (int i = 0; i < services.size(); i++) {
            System.out.println((i + 1) + ". " + services.get(i));
        }
    }
}