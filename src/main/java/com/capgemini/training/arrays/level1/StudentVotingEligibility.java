package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Check voting eligibility for ten students.
public class StudentVotingEligibility {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Declare fixed class size, voting age and the ages array.
        final int STUDENT_COUNT = 10;
        final int VOTING_AGE = 18;
        int[] ages = new int[STUDENT_COUNT];

        // Read each student's age; negative ages are reported below.
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = readInt(input);
        }

        // Check the validity and voting eligibility of every age.
        for (int i = 0; i < ages.length; i++) {
            int age = ages[i];
            if (age < 0) {
                System.err.println("Invalid age: " + age);
            } else if (age >= VOTING_AGE) {
                System.out.println("The student with the age " + age + " can vote.");
            } else {
                System.out.println("The student with the age " + age
                        + " cannot vote.");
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
}
