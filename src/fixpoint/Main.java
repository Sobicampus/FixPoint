package fixpoint;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final RepairShop shop = new RepairShop();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== FixPoint Mobile Care ===");
            System.out.println("1. Admin login");
            System.out.println("2. Customer login");
            System.out.println("0. Exit");

            switch (ask("Choice: ")) {
                case "1" -> adminLogin();
                case "2" -> customerLogin();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private static void adminLogin() {
        String username = ask("Username: ");
        String password = ask("Password: ");
        if (shop.isAdmin(username, password)) {
            System.out.println("Welcome, Admin!");
            showServices();
        } else {
            System.out.println("Wrong username or password.");
        }
    }

    private static void customerLogin() {
        String username = ask("Username: ");
        String password = ask("Password: ");
        Customer customer = shop.findCustomer(username, password);
        if (customer != null) {
            System.out.println("Welcome, " + customer.getName() + "!");
            showServices();
        } else {
            System.out.println("Wrong username or password.");
        }
    }

    private static void showServices() {
        for (RepairService service : shop.getServices()) {
            System.out.println("- " + service);
        }
    }
}