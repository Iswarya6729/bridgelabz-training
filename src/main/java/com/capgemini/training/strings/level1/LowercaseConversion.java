package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Convert text to lowercase using ASCII values.
 * String Lab - Level 1, Practice 10.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class LowercaseConversion {
    // Manually convert English ASCII letters; leave other characters unchanged.
    public static String convertToLowercase(String text) {
        final int CASE_DIFFERENCE = 'a' - 'A';
        char[] result = new char[text.length()];
        for (int i = 0; i < result.length; i++) {
            char character = text.charAt(i);
            if (character >= 'A' && character <= 'Z') {
                character = (char) (character + CASE_DIFFERENCE);
            }
            result[i] = character;
        }
        return new String(result);
    }

    // Compare each UTF-16 character without using equals().
    public static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        String custom = convertToLowercase(text);
        String builtIn = text.toLowerCase(java.util.Locale.ROOT);
        System.out.println("Custom: " + custom);
        System.out.println("Built-in: " + builtIn);
        System.out.println("Results match: " + compareStrings(custom, builtIn));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
