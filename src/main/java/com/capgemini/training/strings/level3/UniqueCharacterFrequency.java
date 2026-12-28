package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Count character frequencies using unique characters.
 * String Lab - Level 3, Practice 5.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class UniqueCharacterFrequency {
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

    // Use character codes as indexes. Start with 256 slots and expand if needed.
    public static int[] countFrequencies(String text) {
        final int BASIC_RANGE = 256;
        int size = BASIC_RANGE;
        for (int i = 0; i < text.length(); i++) {
            size = Math.max(size, text.charAt(i) + 1);
        }
        int[] counts = new int[size];
        for (int i = 0; i < text.length(); i++) {
            counts[text.charAt(i)]++;
        }
        return counts;
    }

    public static String[][] createFrequencyTable(String text) {
        char[] characters = uniqueCharacters(text);
        int[] counts = countFrequencies(text);
        String[][] table = new String[characters.length][2];
        for (int i = 0; i < characters.length; i++) {
            table[i][0] = String.valueOf(characters[i]);
            table[i][1] = String.valueOf(counts[characters[i]]);
        }
        return table;
    }

    public static void displayFrequencies(String[][] table) {
        System.out.printf("%-12s %s%n", "Character", "Frequency");
        for (String[] row : table) {
            String label = row[0].equals(" ") ? "[space]" : row[0];
            System.out.printf("%-12s %s%n", label, row[1]);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        displayFrequencies(createFrequencyTable(text));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
