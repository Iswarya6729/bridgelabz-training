package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Reverse the digits of a number using two arrays.
public class ReverseNumberArray {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read the number and count its digits before allocating arrays.
        final int BASE = 10;
        System.out.print("Enter a nonnegative whole number: ");
        long number = readNumber(input);
        int[] digits = new int[countDigits(number)];
        int[] reversed = new int[digits.length];

        // Save digits in their original left-to-right order.
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = (int) (number % BASE);
            number /= BASE;
        }

        // Copy the original digits into the second array in reverse order.
        for (int i = 0; i < reversed.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        // Print the reversed digits, retaining any leading zeros.
        System.out.print("Reversed number: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i]);
        }
        System.out.println();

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
