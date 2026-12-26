package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Calculate the mean height of eleven football players.
public class FootballMeanHeight {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Create an array for the eleven players.
        final int PLAYER_COUNT = 11;
        double[] heights = new double[PLAYER_COUNT];

        // Read positive heights in centimetres.
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height in cm of player " + (i + 1) + ": ");
            heights[i] = readDouble(input);
            if (heights[i] <= 0) {
                fail("Height must be positive.");
            }
        }

        // Calculate the total and mean using the length property.
        double sum = 0.0;
        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }
        if (!Double.isFinite(sum)) {
            fail("Total height exceeds the numeric range.");
        }
        double mean = sum / heights.length;
        System.out.printf(java.util.Locale.US, "Mean height = %.2f cm%n", mean);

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
