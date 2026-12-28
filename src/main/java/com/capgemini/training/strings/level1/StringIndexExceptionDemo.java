package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Generate and handle StringIndexOutOfBoundsException.
 * String Lab - Level 1, Practice 5.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class StringIndexExceptionDemo {
    public static char generateException(String text) {
        int invalidIndex = text.length();
        return text.charAt(invalidIndex);
    }

    public static void handleException(String text) {
        try {
            System.out.println(generateException(text));
        } catch (StringIndexOutOfBoundsException exception) {
            System.out.println("Handled StringIndexOutOfBoundsException.");
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        try {
            generateException(text);
        } catch (StringIndexOutOfBoundsException exception) {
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
