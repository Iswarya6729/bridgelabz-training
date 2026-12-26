package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Calculate student percentages and grades using parallel arrays.
public class StudentGradesArrays {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read student count and create arrays for marks and results.
        final double MAX_MARK = 100.0;
        final int SUBJECT_COUNT = 3;
        System.out.print("Enter number of students: ");
        int number = readSize(input);
        double[] physics = new double[number];
        double[] chemistry = new double[number];
        double[] maths = new double[number];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Read marks from 0 through 100, retrying invalid input.
        for (int i = 0; i < physics.length; i++) {
            System.out.println("Student " + (i + 1));
            physics[i] = readInRange(input, "Physics: ", 0, MAX_MARK);
            chemistry[i] = readInRange(input, "Chemistry: ", 0, MAX_MARK);
            maths[i] = readInRange(input, "Maths: ", 0, MAX_MARK);
        }

        // Compute percentage and grade for each student.
        for (int i = 0; i < percentages.length; i++) {
            double total = physics[i] + chemistry[i] + maths[i];
            percentages[i] = total / SUBJECT_COUNT;
            grades[i] = getGrade(percentages[i]);
        }

        // Display subject marks, percentage and grade.
        for (int i = 0; i < percentages.length; i++) {
            System.out.printf(java.util.Locale.US,
                    "Student %d: PCM %.2f %.2f %.2f, Percentage %.2f%%, Grade %s%n",
                    i + 1, physics[i], chemistry[i], maths[i],
                    percentages[i], grades[i]);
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

    // Keep asking until a finite number in the required range is entered.
    private static double readInRange(Scanner input, String prompt,
                                      double minimum, double maximum) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                fail("No more input.");
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value) && value >= minimum
                        && value <= maximum) {
                    return value;
                }
            } else {
                input.next(); // Discard an invalid token.
            }
            System.err.println("Invalid value. Enter again.");
        }
    }

    // Apply the grade boundaries given in the lab PDF.
    private static String getGrade(double percentage) {
        final double GRADE_A = 80;
        final double GRADE_B = 70;
        final double GRADE_C = 60;
        final double GRADE_D = 50;
        final double GRADE_E = 40;
        if (percentage >= GRADE_A) {
            return "A";
        } else if (percentage >= GRADE_B) {
            return "B";
        } else if (percentage >= GRADE_C) {
            return "C";
        } else if (percentage >= GRADE_D) {
            return "D";
        } else if (percentage >= GRADE_E) {
            return "E";
        }
        return "R";
    }
}
