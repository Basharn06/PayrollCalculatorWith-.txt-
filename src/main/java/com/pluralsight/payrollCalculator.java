package com.pluralsight;

import java.io.*;

public class payrollCalculator {
    public static void main(String[] args) {
        String fileName = "employees.cvs";

        try {
            // Load the file
            FileReader fileReader = new FileReader(fileName);
            BufferedReader bufReader = new BufferedReader(fileReader);

            String line;

            //Read each line until the end of the file
            while ((line = bufReader.readLine()) != null) {

                // Split line into parts using '|' as the delimiter
                String[] part = line.split("\\|");

                //Copy values into variables and convert data types
                int id = Integer.parseInt(part[0]);
                String name = part[1];
                double hoursWorked = Double.parseDouble(part[2]);
                double payRate = Double.parseDouble(part[3]);

                // Create a new Employee object
                Employee emp = new Employee(id, name, hoursWorked, payRate);

                // Display employee information
                System.out.printf("ID: %-5d Name: %-20s Gross Pay: $%.2f%n",
                        emp.getEmployeeId(), emp.getName(), emp.getGrossPay());
            }

            // Close the file
            bufReader.close();

        } catch (IOException e) { // Catch error if needed
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}
