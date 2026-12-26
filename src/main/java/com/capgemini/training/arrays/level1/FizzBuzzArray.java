package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Store FizzBuzz results in a String array.
public class FizzBuzzArray {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read a positive number and declare fixed divisors.
        final int MAX_NUMBER = 100000;
        final int FIZZ_DIVISOR = 3;
        final int BUZZ_DIVISOR = 5;
        System.out.print("Enter a positive integer: ");
        int number = readInt(input);
        if (number <= 0 || number > MAX_NUMBER) {
            fail("Enter an integer from 1 to " + MAX_NUMBER + ".");
        }
        String[] results = new String[number + 1];

        // Fill positions 0 through number; check both divisors first.
        for (int i = 0; i < results.length; i++) {
            if (i % FIZZ_DIVISOR == 0 && i % BUZZ_DIVISOR == 0) {
                results[i] = "FizzBuzz";
            } else if (i % FIZZ_DIVISOR == 0) {
                results[i] = "Fizz";
            } else if (i % BUZZ_DIVISOR == 0) {
                results[i] = "Buzz";
            } else {
                results[i] = Integer.toString(i);
            }
        }

        // Display each array index and its stored result.
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + i + " = " + results[i]);
        }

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
