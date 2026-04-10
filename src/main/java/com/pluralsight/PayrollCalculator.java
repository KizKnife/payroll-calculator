package com.pluralsight;

import java.util.Scanner;

public class PayrollCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the name: ");
        String name = scanner.next();

        System.out.print("Enter # hours worked: ");
        while (!scanner.hasNextFloat()) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.next();
            System.out.print("Enter # hours worked: ");
        }
        float hoursWorked = scanner.nextFloat();

        System.out.print("Enter pay rate: ");
        while (!scanner.hasNextFloat()) {
            System.out.println("Invalid input. Please enter a valid number.");
            scanner.next();
            System.out.print("Enter pay rate: ");
        }
        float payRate = scanner.nextFloat();

        double grossPay = hoursWorked * payRate;

        System.out.printf(
                        "%nEmployee name: %s%n" +
                        "Hours worked: %.2f hours%n" +
                        "Pay Rate: $%.2f/hr%n" +
                        "Gross Pay: $%.2f%n",
                name, hoursWorked, payRate, grossPay);

        if (hoursWorked > 40) {
            System.out.printf(
                    "%nOvertime achieved!%n" +
                    "Calculating pay...%n%n");
            double overtimePay = (hoursWorked - 40) * (payRate * 1.5);
            System.out.printf(
                            "Overtime pay: $%.2f%n" +
                            "Total gross pay: $%.2f%n",
                    overtimePay, grossPay + overtimePay);

        }
    }
}
