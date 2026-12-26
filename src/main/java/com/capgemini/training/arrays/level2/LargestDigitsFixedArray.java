package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Find the two largest distinct digits using a fixed array.
public class LargestDigitsFixedArray {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read a nonnegative number and allocate a ten-digit array.
        final int BASE = 10;
        final int MAX_DIGIT = 10;
        System.out.print("Enter a nonnegative whole number: ");
        long number = readNumber(input);
        int[] digits = new int[MAX_DIGIT];
        int index = 0;

        // Extract at most ten digits, starting with the units digit.
        do {
            digits[index++] = (int) (number % BASE);
            number /= BASE;
            if (index == digits.length) {
                break;
            }
        } while (number != 0);


        // Find the largest and second-largest distinct stored digits.
        // -1 means that a digit has not yet been found.
        int largest = -1;
        int secondLargest = -1;
        for (int i = 0; i < digits.length && i < index; i++) {
            int digit = digits[i];
            if (digit > largest) {
                secondLargest = largest;
                largest = digit;
            } else if (digit < largest && digit > secondLargest) {
                secondLargest = digit;
            }
        }
        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) {
            System.out.println("Second largest distinct digit: Not available");
        } else {
            System.out.println("Second largest distinct digit: " + secondLargest);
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
}
