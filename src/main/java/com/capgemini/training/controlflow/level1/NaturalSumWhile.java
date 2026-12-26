package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Compare natural-number sums using a while loop.
 * Control Flow - Level 1, Practice 12.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class NaturalSumWhile {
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

        // Compute the expected sum with the mathematical formula.
        long formulaSum = (long) number * (number + 1L) / 2;
        long loopSum = 0;

        // Add each natural number using the requested loop.
        long counter = 1;
        while (counter <= number) {
            loopSum += counter;
            counter++;
        }

        // Compare and display the two results.
        boolean isEqual = loopSum == formulaSum;
        System.out.println("Loop sum = " + loopSum);
        System.out.println("Formula sum = " + formulaSum);
        System.out.println("Both results match: " + isEqual);
    }
}
