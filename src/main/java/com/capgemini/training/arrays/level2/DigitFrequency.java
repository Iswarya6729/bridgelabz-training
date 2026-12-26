package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Count the frequency of all digits using arrays.
public class DigitFrequency {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read the number and allocate the digits and frequency arrays.
        final int BASE = 10;
        System.out.print("Enter a nonnegative whole number: ");
        long number = readNumber(input);
        int[] digits = new int[countDigits(number)];
        int[] frequency = new int[BASE];

        // Separate each digit from the number and store it.
        for (int i = 0; i < digits.length; i++) {
            digits[i] = (int) (number % BASE);
            number /= BASE;
        }

        // Use each digit as an index into its frequency array.
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display the frequency of every digit from 0 through 9.
        for (int i = 0; i < frequency.length; i++) {
            System.out.println("Digit " + i + ": " + frequency[i]);
        }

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
