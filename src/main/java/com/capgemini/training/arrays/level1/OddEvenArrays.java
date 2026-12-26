package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Store odd and even natural numbers in separate arrays.
public class OddEvenArrays {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read a natural number and validate the range.
        final int MAX_NUMBER = 100000;
        System.out.print("Enter a natural number: ");
        int number = readInt(input);
        if (number <= 0 || number > MAX_NUMBER) {
            fail("Enter a natural number up to " + MAX_NUMBER + ".");
        }

        // Allocate separate arrays and counters for odd and even numbers.
        int capacity = number / 2 + 1;
        int[] odd = new int[capacity];
        int[] even = new int[capacity];
        int oddIndex = 0;
        int evenIndex = 0;

        // Store each natural number according to its parity.
        for (int value = 1; value <= number; value++) {
            if (value % 2 == 0) {
                even[evenIndex++] = value;
            } else {
                odd[oddIndex++] = value;
            }
        }

        // Print only the occupied positions of each array.
        System.out.print("Odd numbers: ");
        for (int i = 0; i < odd.length && i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }
        System.out.println();
        System.out.print("Even numbers: ");
        for (int i = 0; i < even.length && i < evenIndex; i++) {
            System.out.print(even[i] + " ");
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

    // Read and validate an integer token.
    private static int readInt(Scanner input) {
        if (!input.hasNextInt()) {
            fail("Enter an integer.");
        }
        return input.nextInt();
    }
}
