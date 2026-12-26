package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Calculate BMI and lab-table status with parallel arrays.
public class BmiParallelArrays {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read team size and allocate arrays for each measurement and result.
        System.out.print("Enter number of persons: ");
        int number = readSize(input);
        double[] weights = new double[number];
        double[] heights = new double[number];
        double[] bmi = new double[number];
        String[] weightStatus = new String[number];

        // Read positive weight in kg and height in metres.
        for (int i = 0; i < weights.length; i++) {
            System.out.println("Person " + (i + 1));
            weights[i] = readPositive(input, "Weight (kg): ");
            heights[i] = readPositive(input, "Height (m): ");
        }

        // Calculate BMI and classify according to the training PDF.
        for (int i = 0; i < bmi.length; i++) {
            bmi[i] = weights[i] / (heights[i] * heights[i]);
            if (!Double.isFinite(bmi[i]) || bmi[i] <= 0) {
                fail("BMI is outside the available numeric range.");
            }
            weightStatus[i] = getStatus(bmi[i]);
        }

        // Display each person's stored height, weight, BMI and status.
        for (int i = 0; i < bmi.length; i++) {
            System.out.printf(java.util.Locale.US,
                    "Person %d: Height %.2f m, Weight %.2f kg, BMI %.2f, %s%n",
                    i + 1, heights[i], weights[i], bmi[i], weightStatus[i]);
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

    // Read a positive array size within a classroom-safe limit.
    private static int readSize(Scanner input) {
        final int MAX_SIZE = 10000;
        int size = readInt(input);
        if (size <= 0 || size > MAX_SIZE) {
            fail("Size must be between 1 and " + MAX_SIZE + ".");
        }
        return size;
    }

    // Keep asking for a finite, strictly positive value.
    private static double readPositive(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                fail("No more input.");
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value) && value > 0) {
                    return value;
                }
            } else {
                input.next();
            }
            System.err.println("Invalid value. Enter a positive number.");
        }
    }

    // Apply the classification table in the lab PDF.
    private static String getStatus(double bmi) {
        final double NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        final double OBESE = 40.0;
        if (bmi < NORMAL) {
            return "Underweight";
        } else if (bmi < OVERWEIGHT) {
            return "Normal";
        } else if (bmi < OBESE) {
            return "Overweight";
        }
        return "Obese";
    }
}
