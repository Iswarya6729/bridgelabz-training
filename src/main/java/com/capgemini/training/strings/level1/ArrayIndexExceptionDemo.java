package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Generate and handle ArrayIndexOutOfBoundsException.
 * String Lab - Level 1, Practice 8.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class ArrayIndexExceptionDemo {
    public static String generateException(String[] names) {
        int invalidIndex = names.length;
        return names[invalidIndex];
    }

    public static void handleException(String[] names) {
        try {
            generateException(names);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Handled ArrayIndexOutOfBoundsException.");
        } catch (RuntimeException exception) {
            System.out.println("Handled runtime exception: " + exception.getMessage());
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter three names: ");
        final int NAME_COUNT = 3;
        String[] names = new String[NAME_COUNT];
        for (int i = 0; i < names.length; i++) {
            names[i] = input.next();
        }
        try {
            generateException(names);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Generated: " + exception.getClass().getSimpleName());
        }
        handleException(names);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
