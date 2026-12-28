package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find frequency using character-code indexes.
 * String Lab - Level 3, Practice 4.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class CharacterFrequency {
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
        int[] counts = countFrequencies(text);
        int distinct = 0;
        for (int count : counts) {
            if (count > 0) {
                distinct++;
            }
        }
        String[][] table = new String[distinct][2];
        int row = 0;
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (counts[character] > 0) {
                table[row][0] = String.valueOf(character);
                table[row++][1] = String.valueOf(counts[character]);
                counts[character] = 0;
            }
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
