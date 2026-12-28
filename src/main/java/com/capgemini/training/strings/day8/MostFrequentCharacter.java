package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class MostFrequentCharacter {
    public static char findMostFrequent(String text) {
        if (text.isEmpty()) {
            throw new IllegalArgumentException("String cannot be empty.");
        }

        // A char is a UTF-16 code unit; allocate a count for each value.
        int[] counts = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < text.length(); i++) {
            counts[text.charAt(i)]++;
        }

        // On a tie, keep the character that appeared first.
        char mostFrequent = text.charAt(0);
        for (int i = 1; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (counts[letter] > counts[mostFrequent]) {
                mostFrequent = letter;
            }
        }
        return mostFrequent;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            char result = findMostFrequent(text);
            System.out.println("Most Frequent Character: '" + result + "'");
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
