package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Trim leading and trailing spaces manually.
 * String Lab - Level 2, Practice 7.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class TrimComparison {
    // String.trim() removes characters whose codes are at most U+0020.
    public static int[] findTrimBounds(String text) {
        final char TRIM_LIMIT = ' ';
        int start = 0, end = text.length();
        while (start < end && text.charAt(start) <= TRIM_LIMIT) {
            start++;
        }
        while (end > start && text.charAt(end - 1) <= TRIM_LIMIT) {
            end--;
        }
        return new int[]{start, end};
    }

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
        System.out.print("Enter text with spaces: ");
        String text = input.nextLine();
        int[] bounds = findTrimBounds(text);
        String custom = createSubstring(text, bounds[0], bounds[1]);
        String builtIn = text.trim();
        System.out.println("Custom: [" + custom + "]");
        System.out.println("Built-in: [" + builtIn + "]");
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
