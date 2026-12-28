package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find unique characters in first-occurrence order.
 * String Lab - Level 3, Practice 2.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class UniqueCharacters {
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

    // Retain the first occurrence of each character, in its original order.
    public static char[] uniqueCharacters(String text) {
        char[] temporary = new char[findLength(text)];
        int count = 0;
        for (int i = 0; i < temporary.length; i++) {
            char current = text.charAt(i);
            boolean seen = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    seen = true;
                    break;
                }
            }
            if (!seen) {
                temporary[count++] = current;
            }
        }
        char[] result = new char[count];
        for (int i = 0; i < count; i++) {
            result[i] = temporary[i];
        }
        return result;
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        char[] result = uniqueCharacters(text);
        System.out.println("Unique characters: " + new String(result));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
