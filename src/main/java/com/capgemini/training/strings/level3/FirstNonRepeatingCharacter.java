package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find the first character occurring once.
 * String Lab - Level 3, Practice 3.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class FirstNonRepeatingCharacter {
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

    // A null Character result means that no non-repeating character exists.
    public static Character findFirstNonRepeating(String text) {
        int[] counts = countFrequencies(text);
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (counts[character] == 1) {
                return character;
            }
        }
        return null;
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        Character result = findFirstNonRepeating(text);
        if (result == null) {
            System.out.println("No non-repeating character.");
        } else {
            System.out.println("First non-repeating character: " + result);
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
