package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        String fileName = "payroll(Sheet1).csv"; // make sure this file exists

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {


            String line = reader.readLine(); // skip header

            while ((line = reader.readLine()) != null) {

                // Step 3: split using |
                String[] tokens = line.split(",");

                // Step 4: convert values
                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                int hoursWorked = Integer.parseInt(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                // Create Employee object
                Employee emp = new Employee(id, name, hoursWorked, payRate);

                // Step 5: display using printf
                System.out.printf("ID: %d | Name: %s | Gross Pay: $%.2f%n",
                        emp.getEmployeeID(),
                        emp.getName(),
                        emp.getGrossPay());
            }

        } catch (IOException e) {
            System.out.println("Error reading file.");
            e.printStackTrace();
        }
    }
}