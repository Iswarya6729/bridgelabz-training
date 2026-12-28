package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Compare strings using charAt and equals.
 * String Lab - Level 1, Practice 1.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class CompareStrings {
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
        System.out.print("Enter two words: ");
        String first = input.next();
        String second = input.next();
        boolean custom = compareStrings(first, second);
        boolean builtIn = first.equals(second);
        System.out.println("Custom comparison: " + custom);
        System.out.println("Built-in comparison: " + builtIn);
        System.out.println("Results match: " + (custom == builtIn));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
