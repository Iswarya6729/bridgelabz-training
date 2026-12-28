package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find string length without length().
 * String Lab - Level 2, Practice 1.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class StringLength {
    // The exception marks the end of the string; this is a lab exercise.
    public static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException exception) {
            return count;
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter word: ");
        String text = input.next();
        int custom = findLength(text);
        int builtIn = text.length();
        System.out.println("Custom length: " + custom);
        System.out.println("Built-in length: " + builtIn);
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
