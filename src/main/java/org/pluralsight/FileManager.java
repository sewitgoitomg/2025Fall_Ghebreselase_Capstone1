package org.pluralsight;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class FileManager {

    public static List<Transaction> readTransactions() {

        List<Transaction> transactions = new ArrayList<>();
        try {
            FileReader fr = new FileReader("src/main/resources/transaction.csv");
            BufferedReader reader = new BufferedReader(fr);

            String line;


            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");

                LocalDate date = LocalDate.parse(parts[0]);
                LocalTime time = LocalTime.parse(parts[1]);
                String description = parts[2];
                String vendor = parts[3];
                double amount = Double.parseDouble(parts[4]);


                Transaction transaction = new Transaction(date, time, description, vendor, amount);

                transactions.add(transaction);

            }

            reader.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found!");
        } catch (IOException e) {
            System.out.println("Error reading file!");
        }

        return transactions;
    }

    public static void writeTransaction(Transaction transaction) {

        try {
            FileWriter fw = new FileWriter("src/main/resources/transaction.csv",true);
            BufferedWriter writer = new BufferedWriter(fw);


            writer.write(transaction.toCSVFormat());
            writer.newLine();

            writer.close();

            System.out.println("Transaction saved successfully!");

        } catch (IOException e) {
            System.out.println("Error writing to file!" + e.getMessage());
        }
    }

}