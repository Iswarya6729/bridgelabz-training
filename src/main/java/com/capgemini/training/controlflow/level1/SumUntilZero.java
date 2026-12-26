package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sum numbers until the user enters zero.
 * Control Flow - Level 1, Practice 10.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class SumUntilZero {
    public static void main(String[] args) {
        // Initialize the running total and read the first number.
        Scanner input = new Scanner(System.in);
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Add every value before the zero sentinel.
        while (number != 0.0) {
            total += number;
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the accumulated total and close input.
        System.out.println("Total = " + total);
        input.close();
    }
}
