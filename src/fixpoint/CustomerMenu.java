package fixpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Menu for a logged-in customer. */
public class CustomerMenu {
    private final Scanner input;
    private final RepairShop shop;
    private final Customer customer;

    public CustomerMenu(Scanner input, RepairShop shop, Customer customer) {
        this.input = input;
        this.shop = shop;
        this.customer = customer;
    }

    public void run() {
        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. View services");
            System.out.println("2. Book a repair");
            System.out.println("3. Check job status");
            System.out.println("0. Log out");

            switch (ask("Choice: ")) {
                case "1" -> showServices();
                case "2" -> bookRepair();
                case "3" -> checkStatus();
                case "0" -> { return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private String ask(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    private int askNumber(String prompt, int min, int max) {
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

    private void showServices() {
        List<RepairService> services = shop.getServices();
        for (int i = 0; i < services.size(); i++) {
            System.out.println((i + 1) + ". " + services.get(i));
        }
    }

    // Lets the customer add devices and services, shows the bill, then books the job
    private void bookRepair() {
        if (shop.getServices().isEmpty()) {
            System.out.println("No services are available.");
            return;
        }
        List<Device> devices = new ArrayList<>();
        do {
            String model = ask("Device model: ");
            while (model.isEmpty()) {
                model = ask("Model cannot be empty. Device model: ");
            }
            Device device = new Device(model);
            chooseServices(device);
            devices.add(device);
        } while (ask("Add another device? (y/n): ").equalsIgnoreCase("y"));

        displayBill(devices);
        if (ask("Confirm booking? (y/n): ").equalsIgnoreCase("y")) {
            int jobNumber = 1001 + shop.getJobs().size();
            shop.getJobs().add(new RepairJob(jobNumber, customer, devices));
            System.out.println("Booked! Your job number is " + jobNumber);
        } else {
            System.out.println("Booking cancelled.");
        }
    }

    private void chooseServices(Device device) {
        List<RepairService> chosen = device.getServices();
        while (true) {
            System.out.println("\nSelected for " + device.getModel() + ": " + chosen);
            System.out.println("1. Add service  2. Remove service  0. Done");

            switch (ask("Choice: ")) {
                case "1" -> {
                    showServices();
                    int number = askNumber("Service number: ", 1, shop.getServices().size());
                    RepairService service = shop.getServices().get(number - 1);
                    if (chosen.contains(service)) {
                        System.out.println("Already selected.");
                    } else {
                        chosen.add(service);
                    }
                }
                case "2" -> {
                    if (chosen.isEmpty()) {
                        System.out.println("Nothing to remove.");
                    } else {
                        for (int i = 0; i < chosen.size(); i++) {
                            System.out.println((i + 1) + ". " + chosen.get(i));
                        }
                        chosen.remove(askNumber("Number to remove: ", 1, chosen.size()) - 1);
                    }
                }
                case "0" -> {
                    if (!chosen.isEmpty()) {
                        return;
                    }
                    System.out.println("Select at least one service.");
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void displayBill(List<Device> devices) {
        int total = 0;
        System.out.println("\n--- Repair Bill ---");
        for (Device device : devices) {
            System.out.println(device.getModel());
            for (RepairService service : device.getServices()) {
                System.out.println("  " + service.getName() + ": LKR " + service.getCharge());
                total += service.getCharge();
            }
            System.out.println("  Inspection fee: LKR " + RepairShop.INSPECTION_FEE);
            total += RepairShop.INSPECTION_FEE;
        }
        int discount = total > 25000 ? total / 10 : 0;
        System.out.println("Total:    LKR " + total);
        System.out.println("Discount: LKR " + discount);
        System.out.println("To pay:   LKR " + (total - discount));
    }

    private void checkStatus() {
        int number = askNumber("Job number: ", 1, 999999);
        for (RepairJob job : shop.getJobs()) {
            if (job.getJobNumber() == number && job.getCustomer() == customer) {
                System.out.println("Status: " + job.getStatus());
                return;
            }
        }
        System.out.println("No job of yours has that number.");
    }
}