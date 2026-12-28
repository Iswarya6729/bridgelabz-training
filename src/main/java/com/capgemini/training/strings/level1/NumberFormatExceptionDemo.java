package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Generate and handle NumberFormatException.
 * String Lab - Level 1, Practice 7.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class NumberFormatExceptionDemo {
    public static int generateException(String text) {
        return Integer.parseInt(text);
    }

    public static void handleException(String text) {
        try {
            int number = generateException(text);
            System.out.println("Parsed integer: " + number);
        } catch (NumberFormatException exception) {
            System.out.println("Handled NumberFormatException: enter a valid integer.");
        } catch (RuntimeException exception) {
            System.out.println("Handled runtime exception: " + exception.getMessage());
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text to parse as an integer: ");
        String text = input.nextLine();
        try {
            generateException(text);
            System.out.println("Valid integer: no exception generated.");
        } catch (NumberFormatException exception) {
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
