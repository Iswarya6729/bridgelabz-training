package com.capgemini.training.strings.level1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.EOFException;
import java.util.Arrays;

/**
 * Find all occurrences of a character using charAt.
 * String Lab - Level 1, shared sample.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class StringAnalyzer {
    public static int[] findAllIndexes(String text, char character) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == character) {
                count++;
            }
        }
        int[] indexes = new int[count];
        int position = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == character) {
                indexes[position++] = i;
            }
        }
        return indexes;
    }

    // BufferedReader.readLine can throw a checked IOException.
    public static String readLine(BufferedReader input) throws IOException {
        String line = input.readLine();
        if (line == null) {
            throw new EOFException("No more input.");
        }
        return line;
    }

    public static void main(String[] args) {
        try (BufferedReader input = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Enter text: ");
            String text = readLine(input);
            System.out.print("Enter one character: ");
            String character = readLine(input);
            if (character.length() != 1) {
                throw new IllegalArgumentException("Enter exactly one character.");
            }
            int[] indexes = findAllIndexes(text, character.charAt(0));
            System.out.println("Indexes: " + Arrays.toString(indexes));
        } catch (IOException exception) {
            System.err.println("Input error: " + exception.getMessage());
        } catch (IllegalArgumentException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
