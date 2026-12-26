package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Calculate student percentages and grades using a marks matrix.
public class StudentGradesMatrix {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Declare subject names and allocate a marks matrix and result arrays.
        final double MAX_MARK = 100.0;
        String[] subjects = {"Physics", "Chemistry", "Maths"};
        System.out.print("Enter number of students: ");
        int number = readSize(input);
        double[][] marks = new double[number][subjects.length];
        double[] percentages = new double[number];
        String[] grades = new String[number];

        // Read every subject mark, retrying input outside 0 through 100.
        for (int row = 0; row < marks.length; row++) {
            System.out.println("Student " + (row + 1));
            for (int column = 0; column < marks[row].length; column++) {
                marks[row][column] = readInRange(input,
                        subjects[column] + ": ", 0, MAX_MARK);
            }
        }

        // Add each row's marks and calculate its percentage and grade.
        for (int row = 0; row < marks.length; row++) {
            double sum = 0.0;
            for (int column = 0; column < marks[row].length; column++) {
                sum += marks[row][column];
            }
            percentages[row] = sum / marks[row].length;
            grades[row] = getGrade(percentages[row]);
        }

        // Display each student and the corresponding marks and result.
        for (int row = 0; row < marks.length; row++) {
            System.out.print("Student " + (row + 1) + ":");
            for (int column = 0; column < marks[row].length; column++) {
                System.out.printf(java.util.Locale.US, " %s %.2f",
                        subjects[column], marks[row][column]);
            }
            System.out.printf(java.util.Locale.US, ", Percentage %.2f%%, Grade %s%n",
                    percentages[row], grades[row]);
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
