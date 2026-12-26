package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Sum numbers until zero or a negative value.
 * Control Flow - Level 1, Practice 11.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class SumUntilNonPositive {
    public static void main(String[] args) {
        // Create input and initialize the running total.
        Scanner input = new Scanner(System.in);
        double total = 0.0;

        // Read values repeatedly until a non-positive sentinel.
        while (true) {
            System.out.print("Enter a number (non-positive to stop): ");
            double number = input.nextDouble();
            if (number <= 0.0) {
                break;
            }
            total += number;
        }

        // Display the total without including the sentinel.
        System.out.println("Total = " + total);
        input.close();
    }
}
