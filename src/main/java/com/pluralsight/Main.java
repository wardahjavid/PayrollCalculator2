package com.pluralsight;

import java.io.*;
import java.util.Scanner;

public class Payroll {
    public static void main(String[] args) {
        String fileName = "employees.csv";
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Please enter the name of the employee file to process. ");
            String enterInputFileName = scanner.nextLine();
            System.out.println("Please enter the name of the payroll file to create payroll file. ");
            String enterOutputFileName = scanner.nextLine();
            BufferedReader reader = new BufferedReader(new FileReader(enterInputFileName));
            BufferedWriter writer = new BufferedWriter(new FileWriter(enterOutputFileName));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] tokens = line.split("\\|");
                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                double hoursWorked = Double.parseDouble(tokens[2]);
                double payRate = Double.parseDouble(tokens[3]);

                Employee employee = new Employee(id, name, hoursWorked, payRate);

                //System.out.printf("Employee ID: %d, Name: %s, Gross Pay: $%.2f%n",
                       // employee.getEmployeeId(), employee.getName(), e
                String outputLine = String.format("%d|%s|%.3f%n", employee.getEmployeeId(),employee.getName(),employee.getGrossPay());
                writer.write(outputLine);
            }
            reader.close();
            writer.close();
        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName);
        }
    }
}
