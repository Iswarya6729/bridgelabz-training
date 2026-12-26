package com.capgemini.training.arrays.level1;

import java.util.Scanner;

// Copy a two-dimensional array into a one-dimensional array.
public class MatrixToArray {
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

        // Allocate a one-dimensional array of the correct size.
        int[] array = new int[rows * columns];
        int index = 0;

        // Copy each element in row-major order.
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                array[index++] = matrix[row][column];
            }
        }

        // Display the flattened array.
        System.out.print("1D array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();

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
