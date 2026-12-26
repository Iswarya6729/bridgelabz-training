package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Classify five numbers and compare first and last.
public class NumberClassification {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Create an array and read all five integers.
        final int NUMBER_COUNT = 5;
        int[] numbers = new int[NUMBER_COUNT];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = readInt(input);
        }

        // Classify every number, including parity of positive values.
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            if (number > 0) {
                if (number % 2 == 0) {
                    System.out.println(number + " is positive and even.");
                } else {
                    System.out.println(number + " is positive and odd.");
                }
            } else if (number < 0) {
                System.out.println(number + " is negative.");
            } else {
                System.out.println(number + " is zero.");
            }
        }

        // Compare the first element with the last element.
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First and last are equal.");
        } else if (first > last) {
            System.out.println("First is greater than last.");
        } else {
            System.out.println("First is less than last.");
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
