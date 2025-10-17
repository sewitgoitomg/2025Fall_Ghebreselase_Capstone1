package org.pluralsight;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Ledger ledger = new Ledger();

    public static void main(String[] args) {
        displayHomeScreen();
    }

    // HOME SCREEN
    public static void displayHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println("\n========================================");
            System.out.println("       FINANCIAL TRACKER");
            System.out.println("========================================");
            System.out.println("D) Add Deposit");
            System.out.println("P) Make Payment (Debit)");
            System.out.println("L) Ledger");
            System.out.println("X) Exit");
            System.out.println("========================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "D":
                    handleAddDeposit();
                    break;
                case "P":
                    handleMakePayment();
                    break;
                case "L":
                    displayLedgerScreen();
                    break;
                case "X":
                    System.out.println("\nThank you for using Financial Tracker!");
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n Invalid option. Please try again.");
            }
        }
    }

    // ADD DEPOSIT
    public static void handleAddDeposit() {
        System.out.println("\n========================================");
        System.out.println("           ADD DEPOSIT");
        System.out.println("========================================");
        try {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine().trim();
        LocalDate date = LocalDate.parse(dateInput);

        System.out.print("Enter time (HH:MM:SS): ");
        String timeInput = scanner.nextLine().trim();
        LocalTime time = LocalTime.parse(timeInput);

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Enter vendor: ");
        String vendor = scanner.nextLine().trim();

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        ledger.addDeposit(date, time, description, vendor, amount);

        System.out.println("\n Deposit added successfully!");
        } catch (DateTimeParseException e) {
            System.out.println("\nInvalid date or time format! Use YYYY-MM-DD and HH:MM:SS.");
        } catch (NumberFormatException e) {
            System.out.println("\nInvalid amount! Please enter a number, e.g., 1000.50.");
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }

    // MAKE PAYMENT
    public static void handleMakePayment() {
        System.out.println("\n========================================");
        System.out.println("          MAKE PAYMENT");
        System.out.println("========================================");
        try {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String dateInput = scanner.nextLine().trim();
        LocalDate date = LocalDate.parse(dateInput);

        System.out.print("Enter time (HH:MM:SS): ");
        String timeInput = scanner.nextLine().trim();
        LocalTime time = LocalTime.parse(timeInput);

        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();

        System.out.print("Enter vendor: ");
        String vendor = scanner.nextLine().trim();

        System.out.print("Enter amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        ledger.addPayment(date, time, description, vendor, amount);

        System.out.println("\n Payment recorded successfully!");
        } catch (DateTimeParseException e) {
            System.out.println("\nInvalid date or time format! Use YYYY-MM-DD and HH:MM:SS.");
        } catch (NumberFormatException e) {
            System.out.println("\nInvalid amount! Please enter a number, e.g., 1000.50.");
        } catch (Exception e) {
            System.out.println("\nError: " + e.getMessage());
        }
        System.out.println("Press Enter to continue...");
        scanner.nextLine();
    }

    // LEDGER SCREEN
    public static void displayLedgerScreen() {
        boolean inLedger = true;

        while (inLedger) {
            System.out.println("\n========================================");
            System.out.println("            LEDGER");
            System.out.println("========================================");
            System.out.println("A) All - Display all entries");
            System.out.println("D) Deposits - Display only deposits");
            System.out.println("P) Payments - Display only payments");
            System.out.println("R) Reports");
            System.out.println("H) Home - Go back to home");
            System.out.println("========================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim().toUpperCase();

            switch (choice) {
                case "A":
                    showAllTransactions();
                    break;
                case "D":
                    showDeposits();
                    break;
                case "P":
                    showPayments();
                    break;
                case "R":
                    displayReportsScreen();
                    break;
                case "H":
                    inLedger = false;
                    break;
                default:
                    System.out.println("\n Invalid option. Please try again.");
            }
        }
    }

    // REPORTS SCREEN
    public static void displayReportsScreen() {
        boolean inReports = true;

        while (inReports) {
            System.out.println("\n========================================");
            System.out.println("            REPORTS");
            System.out.println("========================================");
            System.out.println("1) Month To Date");
            System.out.println("2) Previous Month");
            System.out.println("3) Year To Date");
            System.out.println("4) Previous Year");
            System.out.println("5) Search by Vendor");
            System.out.println("6) Search by Description");
            System.out.println("0) Back - Return to Ledger");
            System.out.println("========================================");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showMonthToDate();
                    break;
                case "2":
                    showPreviousMonth();
                    break;
                case "3":
                    showYearToDate();
                    break;
                case "4":
                    showPreviousYear();
                    break;
                case "5":
                    showSearchByVendor();
                    break;
                case "6":
                    showSearchByDescription();
                    break;
                case "0":
                    inReports = false;
                    break;
                default:
                    System.out.println("\n Invalid option. Please try again.");
            }
        }
    }

    // Displays any list of transactions
    public static void displayTransactions(String title, List<Transaction> transactions) {
        System.out.println("\n========================================");
        System.out.println("       " + title);
        System.out.println("========================================");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            System.out.println("Total: " + transactions.size() + " transactions\n");

            System.out.println("Date       | Time     | Description           | Vendor          | Amount");

            for (Transaction t : transactions) {
                System.out.printf("%-10s | %-8s | %-20s | %-15s | $%.2f%n",
                        t.getDate(),
                        t.getTime(),
                        t.getDescription(),
                        t.getVendor(),
                        t.getAmount()
                );
            }
        }

        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // DISPLAY METHODS
    public static void showAllTransactions() {
        displayTransactions("ALL TRANSACTIONS", ledger.getAllTransactions());
    }

    public static void showDeposits() {
        displayTransactions("DEPOSITS ONLY", ledger.getDeposits());
    }

    public static void showPayments() {
        displayTransactions("PAYMENTS ONLY", ledger.getPayments());
    }

    public static void showMonthToDate() {
        displayTransactions("MONTH TO DATE REPORT", ledger.getMonthToDate());
    }

    public static void showPreviousMonth() {
        displayTransactions("PREVIOUS MONTH REPORT", ledger.getPreviousMonth());
    }

    public static void showYearToDate() {
        displayTransactions("YEAR TO DATE REPORT", ledger.getYearToDate());
    }

    public static void showPreviousYear() {
        displayTransactions("PREVIOUS YEAR REPORT", ledger.getPreviousYear());
    }

    public static void showSearchByVendor() {
        System.out.print("Enter vendor name: ");
        String vendorName = scanner.nextLine().trim();
        displayTransactions("SEARCH BY VENDOR: " + vendorName, ledger.searchByVendor(vendorName));
    }
    public static  void showSearchByDescription(){
        System.out.print("Enter description: ");
        String description = scanner.nextLine().trim();
        displayTransactions("SEARCH BY DESCRIPTION", ledger.searchByDescription(description));
    }
}