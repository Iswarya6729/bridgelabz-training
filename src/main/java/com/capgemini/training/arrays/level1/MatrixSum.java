package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Display a matrix and sum its elements.
public class MatrixSum {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Read and validate the dimensions before allocating the matrix.
        System.out.print("Enter rows and columns: ");
        int rows = readSize(input);
        int columns = readSize(input);
        final int MAX_ELEMENTS = 1000000;
        if ((long) rows * columns > MAX_ELEMENTS) {
            fail("Matrix is too large.");
        }
        int[][] matrix = new int[rows][columns];

        // Read the elements row by row.
        System.out.println("Enter matrix elements:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                matrix[row][column] = readInt(input);
            }
        }

        // Display each row while accumulating the total.
        long sum = 0;
        System.out.println("Matrix:");
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                System.out.print(matrix[row][column] + " ");
                sum += matrix[row][column];
            }
            System.out.println();
        }
        System.out.println("Sum of matrix elements: " + sum);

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
}
