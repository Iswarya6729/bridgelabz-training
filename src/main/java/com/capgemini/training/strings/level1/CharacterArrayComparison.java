package com.capgemini.training.strings.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Return and compare character arrays.
 * String Lab - Level 1, Practice 3.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class CharacterArrayComparison {
    public static char[] extractCharacters(String text) {
        char[] result = new char[text.length()];
        for (int i = 0; i < result.length; i++) {
            result[i] = text.charAt(i);
        }
        return result;
    }

    public static boolean compareArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    private static void run(Scanner input) {
        System.out.print("Enter a word: ");
        String text = input.next();
        char[] custom = extractCharacters(text);
        char[] builtIn = text.toCharArray();
        System.out.println("Custom: " + java.util.Arrays.toString(custom));
        System.out.println("Built-in: " + java.util.Arrays.toString(builtIn));
        System.out.println("Results match: " + compareArrays(custom, builtIn));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
