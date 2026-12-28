package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Create and compare substrings.
 * String Lab - Level 1, Practice 2.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class SubstringComparison {
    // Use an exclusive end index, just like String.substring().
    public static String createSubstring(String text, int start, int end) {
        if (start < 0 || end < start || end > text.length()) {
            throw new IllegalArgumentException("Invalid substring indexes.");
        }
        char[] characters = new char[end - start];
        for (int i = start; i < end; i++) {
            characters[i - start] = text.charAt(i);
        }
        return new String(characters);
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
        System.out.print("Enter word, start index and exclusive end index: ");
        String text = input.next();
        int start = input.nextInt();
        int end = input.nextInt();
        String custom = createSubstring(text, start, end);
        String builtIn = text.substring(start, end);
        System.out.println("Custom substring: " + custom);
        System.out.println("Built-in substring: " + builtIn);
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
