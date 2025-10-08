package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class payrollCalculator {
    public static void main(String[] args) {
        // user input
        Scanner sc = new Scanner(System.in);

        // ask input file name
        System.out.print("Enter input file name: (ex: employees.csv):  ");
        String inputFile = sc.nextLine();

        // ask output file name
        System.out.print("Enter output file name (ex: payroll-sept-2023.json): ");
        String outputFile = sc.nextLine();

        // check if JSON
        boolean isJson = outputFile.endsWith(".json");

        try {
            // read file
            BufferedReader reader = new BufferedReader(new FileReader(inputFile));

            // write file
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            // write start if JSON
            if (isJson) writer.write("[\n");
            else writer.write("id|name|gross pay\n");

            // read each line
            String line;
            boolean first = true; // for JSON commas
            while ((line = reader.readLine()) != null) {

                // split parts
                String[] parts = line.split("\\|");

                // get data
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double hours = Double.parseDouble(parts[2]);
                double rate = Double.parseDouble(parts[3]);

                // calculate gross pay
                double grossPay = hours * rate;

                // write JSON format
                if (isJson) {
                    if (!first) writer.write(",\n");
                    writer.write("  { \"id\": " + id + ", \"name\": \"" + name + "\", \"grossPay\": " + grossPay + " }");
                    first = false;
                }
                // write CSV format
                else {
                    writer.write(id + "|" + name + "|" + grossPay + "\n");
                }
            }

            // write end if JSON
            if (isJson) writer.write("\n]");

            // close files
            reader.close();
            writer.close();

            // done message
            System.out.println("Payroll saved to " + outputFile);

        } catch (IOException e) {
            // error message
            System.out.println("Error: " + e.getMessage());
        }
    }
}
