package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Check whether the sum of proper divisors exceeds the number.
 * Control Flow - Level 3, Practice 9.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class AbundantNumber {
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

        // Initialize the sum of proper divisors.
        long sum = 0;

        // Check every potential divisor smaller than the input.
        for (int divisor = 1; divisor < number; divisor++) {
            if (number % divisor == 0) {
                sum += divisor;
            }
        }

        // Compare the proper-divisor sum with the original number.
        boolean isAbundant = sum > number;
        System.out.println("Sum of proper divisors = " + sum);
        if (isAbundant) {
            System.out.println(number + " is an Abundant Number");
        } else {
            System.out.println(number + " is not an Abundant Number");
        }
    }
}
