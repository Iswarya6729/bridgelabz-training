package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Count character frequencies with nested loops.
 * String Lab - Level 3, Practice 6.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class NestedLoopFrequency {
    // Track duplicate positions separately so the actual digit '0' is preserved.
    public static String[] findFrequencies(String text) {
        char[] characters = text.toCharArray();
        int[] frequencies = new int[characters.length];
        boolean[] visited = new boolean[characters.length];
        int distinct = 0;
        for (int i = 0; i < characters.length; i++) {
            if (visited[i]) {
                continue;
            }
            frequencies[i] = 1;
            distinct++;
            for (int j = i + 1; j < characters.length; j++) {
                if (characters[i] == characters[j]) {
                    frequencies[i]++;
                    visited[j] = true;
                }
            }
        }
        String[] result = new String[distinct];
        int index = 0;
        for (int i = 0; i < characters.length; i++) {
            if (!visited[i]) {
                String label = characters[i] == ' ' ? "[space]" : String.valueOf(characters[i]);
                result[index++] = label + ": " + frequencies[i];
            }
        }
        return result;
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        String[] result = findFrequencies(text);
        for (String row : result) {
            System.out.println(row);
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
