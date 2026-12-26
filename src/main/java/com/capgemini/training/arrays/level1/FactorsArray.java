package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Find factors using an array that doubles when full.
public class FactorsArray {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read a positive integer and initialize a factor array.
        final int MAX_NUMBER = 1000000;
        int maxFactor = 10;
        System.out.print("Enter a positive integer: ");
        int number = readInt(input);
        if (number <= 0 || number > MAX_NUMBER) {
            fail("Enter an integer from 1 to " + MAX_NUMBER + ".");
        }
        int[] factors = new int[maxFactor];
        int index = 0;

        // Find each factor and grow the array if its capacity is reached.
        for (int candidate = 1; candidate <= number; candidate++) {
            if (number % candidate == 0) {
                if (index == factors.length) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    // Copy the existing elements into the larger array.
                    for (int i = 0; i < factors.length; i++) {
                        temp[i] = factors[i];
                    }
                    factors = temp;
                }
                factors[index++] = candidate;
            }
        }

        // Print the factors that were stored.
        System.out.print("Factors: ");
        for (int i = 0; i < factors.length && i < index; i++) {
            System.out.print(factors[i] + " ");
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
