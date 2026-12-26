package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Store up to ten positive numbers and compute the total.
public class PositiveValuesSum {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Declare the array, count of stored values and total.
        final int MAX_VALUES = 10;
        double[] values = new double[MAX_VALUES];
        int index = 0;
        double total = 0.0;

        // Stop when the array is full or the user enters a nonpositive value.
        while (true) {
            if (index == values.length) {
                break;
            }
            System.out.print("Enter a positive number (0 or negative to stop): ");
            double value = readDouble(input);
            if (value <= 0) {
                break;
            }
            values[index] = value;
            index++;
        }

        // Display and sum only the elements actually entered.
        System.out.println("Stored values:");
        for (int i = 0; i < values.length && i < index; i++) {
            System.out.println(values[i]);
            total += values[i];
        }
        if (!Double.isFinite(total)) {
            fail("Total exceeds the available numeric range.");
        }
        System.out.println("Total = " + total);

        // Close the Scanner after finishing.
        input.close();
    }

    // Display an error and stop with a nonzero exit status.
    private static void fail(String message) {
        System.err.println("Invalid input: " + message);
        System.exit(1);
    }

    // Read and validate a finite decimal number.
    private static double readDouble(Scanner input) {
        if (!input.hasNextDouble()) {
            fail("Enter a number.");
        }
        double number = input.nextDouble();
        if (!Double.isFinite(number)) {
            fail("Enter a finite number.");
        }
        return number;
    }
}
