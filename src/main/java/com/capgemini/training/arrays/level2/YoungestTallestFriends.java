package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Find the youngest and tallest of three friends.
public class YoungestTallestFriends {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Store the fixed names and allocate parallel arrays.
        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[names.length];
        double[] heights = new double[names.length];

        // Read and validate each friend's age and height.
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = readInt(input);
            if (ages[i] < 0) {
                fail("Age cannot be negative.");
            }
            System.out.print("Enter height in cm of " + names[i] + ": ");
            heights[i] = readDouble(input);
            if (heights[i] <= 0) {
                fail("Height must be positive.");
            }
        }

        // Find the indices of the minimum age and maximum height.
        int youngest = 0;
        int tallest = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }

        // Report every friend tied for youngest or tallest.
        for (int i = 0; i < names.length; i++) {
            if (ages[i] == ages[youngest]) {
                System.out.println("Youngest: " + names[i] + " (" + ages[i] + ")");
            }
            if (heights[i] == heights[tallest]) {
                System.out.println("Tallest: " + names[i] + " ("
                        + heights[i] + " cm)");
            }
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
