package Q3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TaxAdministrationSystem{
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<TaxRecord> records = new ArrayList<>();
    private static int nextId = 1;

    public static void main(String[] args) {
        System.out.println("27685" + "=== Tax Administration System (Menu-driven) ===");
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> createTaxRecord();
                case "2" -> declareIncome();
                case "3" -> assessTax();
                case "4" -> makePayment();
                case "5" -> viewRecords();
                case "6" -> running = false;
                default -> System.out.println("27685" + " " + "Invalid option. Choose 1-6.");
            }
        }
        System.out.println("27685" + " " + "Exiting. Goodbye!");
    }

    private static void printMenu() {
        System.out.println("27685" + "\n1. Create Taxpayer Record\n2. Declare Income\n3. Assess Tax\n4. Make Payment\n5. View All Records\n6. Exit\nChoose: ");
    }

    private static void createTaxRecord() {
        try {
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("NID: ");
            String nid = scanner.nextLine().trim();
            System.out.print("Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Company (or '-' if none): ");
            String company = scanner.nextLine().trim();
            if (company.equals("-")) company = "N/A";
            System.out.print("Monthly Salary: ");
            double salary = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Declared Annual Income: ");
            double declared = Double.parseDouble(scanner.nextLine().trim());

            TaxRecord tr = new TaxRecord(name, nid, age, company, salary, declared);
            tr.id = nextId++;
            records.add(tr);
            System.out.println("27685" + " " + "Record created: " + tr);
        } catch (NumberFormatException nfe) {
            System.out.println("27685" + " " + "Invalid number. Please try again.");
        } catch (TaxDataException tde) {
            System.out.println("27685" + " " + "Validation error: " + tde.getMessage());
        } catch (Exception e) {
            System.out.println("27685" + " " + "Unexpected error: " + e.getMessage());
        }
    }

    private static TaxRecord findByNid(String nid) {
        for (TaxRecord r : records) if (r.getNid().equals(nid)) return r;
        return null;
    }

    private static void declareIncome() {
        System.out.print("Enter NID to update declared income: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("27685" + " " + "Record not found."); return; }
        try {
            System.out.print("New declared annual income: ");
            double declared = Double.parseDouble(scanner.nextLine().trim());
            r.setDeclaredIncome(declared);
            r.assessTax();
            System.out.println("27685" +" " + "Updated: " + r);
        } catch (NumberFormatException nfe) {
            System.out.println("27685" + " " + "Invalid number.");
        } catch (TaxDataException tde) {
            System.out.println("27685" + " " + "Validation error: " + tde.getMessage());
        }
    }

    private static void assessTax() {
        System.out.print("Enter NID to assess tax: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("27685" + " " + "Record not found."); return; }
        r.assessTax();
        System.out.println("27685" + " " + "Assessed: assessedTax= " + String.format("%.2f", r.getAssessedTax()) + ", payable= " + String.format("%.2f", r.computePayableTax()));
    }

    private static void makePayment() {
        System.out.print("Enter NID to make payment: ");
        String nid = scanner.nextLine().trim();
        TaxRecord r = findByNid(nid);
        if (r == null) { System.out.println("27685" +" " + "Record not found."); return; }
        try {
            System.out.print("Payment amount: ");
            double amt = Double.parseDouble(scanner.nextLine().trim());
            r.makePayment(amt);
            System.out.println("27685" + " " + "Payment accepted. Remaining payable: " + String.format("%.2f", r.computePayableTax()));
        } catch (NumberFormatException nfe) {
            System.out.println("27685" + " " + "Invalid number.");
        } catch (TaxDataException tde) {
            System.out.println("27685" + " " + "Payment error: " + tde.getMessage());
        }
    }

    private static void viewRecords() {
        if (records.isEmpty()) {
            System.out.println("27685" + " " + "No records yet.");
            return;
        }
        System.out.println("27685" + " " + "--- All Tax Records ---");
        for (TaxRecord r : records) {
            System.out.println("27685" + " " + r);
        }
    }
}
