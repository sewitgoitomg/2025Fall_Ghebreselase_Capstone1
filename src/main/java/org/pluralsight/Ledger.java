package org.pluralsight;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Ledger {

    private FileManager fileManager;

    public Ledger(){
        this.fileManager = new FileManager();
    }

    public List<Transaction> getAllTransactions() {
        return FileManager.readTransactions();
    }

    // Getting deposits - positive amount
    public List<Transaction> getDeposits() {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> deposits = new ArrayList<>();

        for (Transaction transaction : allTransactions) {
            if (transaction.getAmount() > 0) {
                deposits.add(transaction);
            }
        }

        return deposits;
    }

    // Only payments - negative amounts
    public List<Transaction> getPayments() {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> payments = new ArrayList<>();

        for (Transaction t : allTransactions) {
            if (t.getAmount() < 0) {
                payments.add(t);
            }
        }

        return payments;
    }

    // Adding deposit
    public void addDeposit(LocalDate date, LocalTime time, String description, String vendor, double amount) {
        if (amount < 0) {
            amount = Math.abs(amount);
        }

        FileManager.writeTransaction(new Transaction(date, time, description, vendor, amount));
    }

    // Adding payment
    public void addPayment(LocalDate date, LocalTime time, String description, String vendor, double amount) {
        if (amount > 0) {
            amount = -amount;
        }

        FileManager.writeTransaction( new Transaction(date, time, description, vendor, amount));
    }

    // Report: Month To Date
    public List<Transaction> getMonthToDate() {
        List<Transaction> allTransactions = FileManager.readTransactions();
         List<Transaction> filtered = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate startMonth = today.withDayOfMonth(1);

        for (Transaction transaction : allTransactions) {
            LocalDate date = transaction.getDate();

            if (!date.isBefore(startMonth) && !date.isAfter(today)) {
                filtered.add(transaction);

            }
        }

        return filtered;
    }

    // Report: Previous Month
    public List<Transaction> getPreviousMonth() {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> filtered = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate startOfPreviousMonth = today.minusMonths(1).withDayOfMonth(1);
        LocalDate endOfPreviousMonth = startOfPreviousMonth.withDayOfMonth(
                startOfPreviousMonth.lengthOfMonth()
        );

        for (Transaction t : allTransactions) {
            LocalDate transactionDate = t.getDate();

            if (!transactionDate.isBefore(startOfPreviousMonth) &&
                    !transactionDate.isAfter(endOfPreviousMonth)) {
                filtered.add(t);
            }
        }

        return filtered;
    }

    // Report: Year to Date
    public List<Transaction> getYearToDate() {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> filtered = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate startOfYear = today.withDayOfYear(1);

        for (Transaction t : allTransactions) {
            LocalDate transactionDate = t.getDate();

            if (!transactionDate.isBefore(startOfYear) &&
                    !transactionDate.isAfter(today)) {
                filtered.add(t);
            }
        }

        return filtered;
    }

    //  Report: Previous Year
    public List<Transaction> getPreviousYear() {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> filtered = new ArrayList<>();

        LocalDate today = LocalDate.now();
        LocalDate startOfPreviousYear = today.minusYears(1).withDayOfYear(1);
        LocalDate endOfPreviousYear = today.minusYears(1).withMonth(12).withDayOfMonth(31);

        for (Transaction t : allTransactions) {
            LocalDate transactionDate = t.getDate();

            if (!transactionDate.isBefore(startOfPreviousYear) &&
                    !transactionDate.isAfter(endOfPreviousYear)) {
                filtered.add(t);
            }
        }

        return filtered;
    }

    // Search by Vendor
    public List<Transaction> searchByVendor(String vendorName) {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> filtered = new ArrayList<>();

        for (Transaction t : allTransactions) {
            if (t.getVendor().equalsIgnoreCase(vendorName)) {
                filtered.add(t);
            }
        }

        return filtered;
    }

    //Search by Description
    public List<Transaction> searchByDescription(String description) {
        List<Transaction> allTransactions = FileManager.readTransactions();
        List<Transaction> filtered = new ArrayList<>();
        for (Transaction t : allTransactions) {
            if (t.getDescription().equalsIgnoreCase(description)) {
                filtered.add(t);
            }
        }
        return filtered;
    }
}