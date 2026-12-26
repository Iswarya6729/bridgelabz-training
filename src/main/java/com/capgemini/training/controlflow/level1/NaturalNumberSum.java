package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check a natural number and calculate its sum.
 * Control Flow - Level 1, Practice 4.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class NaturalNumberSum {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Reject values outside the natural-number range.
        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }

        // Use long arithmetic to avoid int overflow in the formula.
        long sum = (long) number * (number + 1L) / 2;

        // Display the calculated sum.
        System.out.println("The sum of " + number + " natural numbers is " + sum);
    }
}
