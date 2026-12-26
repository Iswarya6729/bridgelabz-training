package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Find proper factors using a for loop.
 * Control Flow - Level 2, Practice 7.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class FactorsFor {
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

        // Find proper factors: positive divisors smaller than the number.
        System.out.println("Factors of " + number + " (excluding itself):");
        for (int counter = 1; counter < number; counter++) {
            if (number % counter == 0) {
                System.out.println(counter);
            }
        }
    }
}
