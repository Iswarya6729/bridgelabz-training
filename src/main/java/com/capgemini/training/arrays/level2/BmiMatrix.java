package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Calculate BMI and lab-table status using a two-dimensional array.
public class BmiMatrix {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Define matrix columns and allocate the matrix and status array.
        final int WEIGHT = 0;
        final int HEIGHT = 1;
        final int BMI = 2;
        final int COLUMN_COUNT = 3;
        System.out.print("Enter number of persons: ");
        int number = readSize(input);
        double[][] personData = new double[number][COLUMN_COUNT];
        String[] weightStatus = new String[number];

        // Read validated measurements for every person.
        for (int i = 0; i < personData.length; i++) {
            System.out.println("Person " + (i + 1));
            personData[i][WEIGHT] = readPositive(input, "Weight (kg): ");
            personData[i][HEIGHT] = readPositive(input, "Height (m): ");
        }

        // Calculate the BMI column and store the lab-table status.
        for (int i = 0; i < personData.length; i++) {
            double height = personData[i][HEIGHT];
            personData[i][BMI] = personData[i][WEIGHT] / (height * height);
            if (!Double.isFinite(personData[i][BMI]) || personData[i][BMI] <= 0) {
                fail("BMI is outside the available numeric range.");
            }
            weightStatus[i] = getStatus(personData[i][BMI]);
        }

        // Display the data stored in each row.
        for (int i = 0; i < personData.length; i++) {
            System.out.printf(java.util.Locale.US,
                    "Person %d: Height %.2f m, Weight %.2f kg, BMI %.2f, %s%n",
                    i + 1, personData[i][HEIGHT], personData[i][WEIGHT],
                    personData[i][BMI], weightStatus[i]);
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
