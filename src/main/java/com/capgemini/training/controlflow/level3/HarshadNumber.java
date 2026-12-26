package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Check whether a positive number is divisible by its digit sum.
 * Control Flow - Level 3, Practice 8.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class HarshadNumber {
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

        // Preserve the number and accumulate its digits.
        int remainingNumber = number;
        int sum = 0;
        final int DECIMAL_BASE = 10;

        // Extract each digit until no digits remain.
        while (remainingNumber != 0) {
            sum += remainingNumber % DECIMAL_BASE;
            remainingNumber /= DECIMAL_BASE;
        }

        // A zero remainder means the number is Harshad.
        boolean isHarshad = number % sum == 0;
        if (isHarshad) {
            System.out.println(number + " is a Harshad Number");
        } else {
            System.out.println(number + " is not a Harshad Number");
        }
    }
}
