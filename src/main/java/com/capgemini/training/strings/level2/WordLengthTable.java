package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Display words and their lengths.
 * String Lab - Level 2, Practice 3.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class WordLengthTable {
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

    // Count words, record their start/end positions, then extract each word.
    public static String[] splitWords(String text) {
        int textLength = findLength(text);
        int wordCount = 0;
        boolean insideWord = false;
        for (int i = 0; i < textLength; i++) {
            if (Character.isWhitespace(text.charAt(i))) {
                insideWord = false;
            } else if (!insideWord) {
                wordCount++;
                insideWord = true;
            }
        }
        int[] starts = new int[wordCount];
        int[] ends = new int[wordCount];
        int index = 0;
        int position = 0;
        while (position < textLength) {
            while (position < textLength && Character.isWhitespace(text.charAt(position))) {
                position++;
            }
            if (position == textLength) {
                break;
            }
            starts[index] = position;
            while (position < textLength && !Character.isWhitespace(text.charAt(position))) {
                position++;
            }
            ends[index++] = position;
        }
        String[] result = new String[wordCount];
        for (int i = 0; i < result.length; i++) {
            char[] letters = new char[ends[i] - starts[i]];
            for (int j = 0; j < letters.length; j++) {
                letters[j] = text.charAt(starts[i] + j);
            }
            result[i] = new String(letters);
        }
        return result;
    }

    public static String[][] createWordLengthTable(String[] words) {
        final int COLUMN_COUNT = 2;
        String[][] table = new String[words.length][COLUMN_COUNT];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-20s %s%n", "Word", "Length");
        for (String[] row : table) {
            int wordLength = Integer.parseInt(row[1]);
            System.out.printf("%-20s %d%n", row[0], wordLength);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        String[] wordArray = splitWords(text);
        String[][] table = createWordLengthTable(wordArray);
        displayTable(table);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
