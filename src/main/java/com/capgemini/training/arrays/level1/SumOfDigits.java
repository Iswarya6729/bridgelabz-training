package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Find the sum of digits using an array.
public class SumOfDigits {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read a nonnegative number and count its digits.
        System.out.print("Enter a nonnegative number: ");
        long number = readNumber(input);
        final int BASE = 10;
        int[] digits = new int[countDigits(number)];

        // Extract and store each digit from right to left.
        long remaining = number;
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (remaining % BASE);
            remaining /= BASE;
        }

        // Traverse the array and add every digit.
        int sum = 0;
        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }
        System.out.println("Sum of Digits: " + sum);

        // Close the Scanner after finishing.
        input.close();
    }

    // Display an error and stop with a nonzero exit status.
    private static void fail(String message) {
        System.err.println("Invalid input: " + message);
        System.exit(1);
    }

    // Read a nonnegative whole number (up to Long.MAX_VALUE).
    private static long readNumber(Scanner input) {
        if (!input.hasNextLong()) {
            fail("Enter a nonnegative whole number.");
        }
        long number = input.nextLong();
        if (number < 0) {
            fail("Number cannot be negative.");
        }
        return number;
    }

    // Count digits, including one digit for zero.
    private static int countDigits(long number) {
        final int BASE = 10;
        int count = 0;
        do {
            count++;
            number /= BASE;
        } while (number > 0);
        return count;
    }
}
