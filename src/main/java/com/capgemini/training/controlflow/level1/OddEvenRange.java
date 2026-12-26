package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Print odd and even numbers in a natural-number range.
 * Control Flow - Level 1, Practice 16.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class OddEvenRange {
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

        // Use the remainder after division by two to classify each number.
        final int DIVISOR = 2;
        for (long counter = 1; counter <= number; counter++) {
            if (counter % DIVISOR == 0) {
                System.out.println(counter + " is even");
            } else {
                System.out.println(counter + " is odd");
            }
        }
    }
}
