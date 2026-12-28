package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Split text manually and compare with split().
 * String Lab - Level 2, Practice 2.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class WordSplitComparison {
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

    public static boolean compareArrays(String[] first, String[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }
        return true;
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        String[] custom = splitWords(text);
        String trimmed = text.strip();
        String[] builtIn = trimmed.isEmpty() ? new String[0]
                : trimmed.split("\\p{javaWhitespace}+");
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
