package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Store and display the multiplication table from 6 to 9.
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Declare the multiplier range and read the number.
        final int START = 6;
        final int END = 9;
        System.out.print("Enter an integer: ");
        int number = readInt(input);
        if ((long) number * END > Integer.MAX_VALUE
                || (long) number * END < Integer.MIN_VALUE) {
            fail("Multiplication results exceed integer range.");
        }
        int[] multiplicationResult = new int[END - START + 1];

        // Store the products before displaying them.
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = START + i;
            multiplicationResult[i] = number * multiplier;
        }
        for (int i = 0; i < multiplicationResult.length; i++) {
            int multiplier = START + i;
            System.out.println(number + " * " + multiplier + " = "
                    + multiplicationResult[i]);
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
