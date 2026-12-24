package fixpoint;

import java.util.Scanner;

/** Lets the admin view, search and update repair jobs. */
public class JobMenu {
    private final Scanner input;
    private final RepairShop shop;

    public JobMenu(Scanner input, RepairShop shop) {
        this.input = input;
        this.shop = shop;
    }

    public void viewAll() {
        if (shop.getJobs().isEmpty()) {
            System.out.println("No jobs yet.");
        }
        for (RepairJob job : shop.getJobs()) {
            show(job);
        }
    }

    public void searchAndUpdate() {
        System.out.print("Job number: ");
        String number = input.nextLine().trim();
        for (RepairJob job : shop.getJobs()) {
            if (String.valueOf(job.getJobNumber()).equals(number)) {
                show(job);
                updateStatus(job);
                return;
            }
        }
        System.out.println("Job not found.");
    }

    private void show(RepairJob job) {
        System.out.println("Job " + job.getJobNumber() + " | "
                + job.getCustomer().getName() + " | " + job.getStatus());
        for (Device device : job.getDevices()) {
            System.out.println("  " + device.getModel() + ": " + device.getServices());
        }
    }

    private void updateStatus(RepairJob job) {
        JobStatus[] statuses = JobStatus.values();
        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i + 1) + ". " + statuses[i]);
        }
        System.out.print("New status (Enter to skip): ");
        String choice = input.nextLine().trim();
        if (choice.matches("[1-4]")) {
            job.setStatus(statuses[Integer.parseInt(choice) - 1]);
            System.out.println("Status updated.");
        } else {
            System.out.println("Status not changed.");
        }
    }
}