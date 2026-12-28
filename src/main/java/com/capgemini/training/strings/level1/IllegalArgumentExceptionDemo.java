package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Demonstrate invalid substring arguments.
 * String Lab - Level 1, Practice 6.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class IllegalArgumentExceptionDemo {
    // Java substring throws IndexOutOfBoundsException for reversed indexes.
    public static String generateSubstringException(String text) {
        int start = 1;
        int end = 0;
        return text.substring(start, end);
    }

    // Explicit argument validation demonstrates IllegalArgumentException.
    public static String generateException(String text) {
        int start = 1;
        int end = 0;
        if (start > end) {
            throw new IllegalArgumentException("Start cannot exceed end.");
        }
        return text.substring(start, end);
    }

    public static void handleException(String text) {
        try {
            generateException(text);
        } catch (IllegalArgumentException exception) {
            System.out.println("Handled IllegalArgumentException: " + exception.getMessage());
        } catch (RuntimeException exception) {
            System.out.println("Handled runtime exception: " + exception.getMessage());
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        try {
            generateSubstringException(text);
        } catch (RuntimeException exception) {
            System.out.println("Built-in substring throws: "
                    + exception.getClass().getSimpleName());
        }
        try {
            generateException(text);
        } catch (IllegalArgumentException exception) {
            System.out.println("Generated: " + exception.getClass().getSimpleName());
        }
        handleException(text);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
