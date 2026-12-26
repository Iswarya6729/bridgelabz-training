package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculate employee bonus based on service years.
 * Control Flow - Level 2, Practice 2.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class EmployeeBonusLevel2 {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary and years of service: ");
        double salary = input.nextDouble();
        int yearsOfService = input.nextInt();
        input.close();

        // Employees receive a five percent bonus after five years.
        final int MINIMUM_YEARS = 5;
        final double BONUS_RATE = 0.05;
        double bonus = 0.0;
        if (salary < 0 || yearsOfService < 0) {
            System.out.println("Invalid salary or service years.");
            return;
        }
        if (yearsOfService > MINIMUM_YEARS) {
            bonus = salary * BONUS_RATE;
        }

        // Display the bonus amount.
        System.out.println("Bonus = " + bonus);
    }
}
