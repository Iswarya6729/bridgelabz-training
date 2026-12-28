package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class LongestWord {
    public static String findLongestWord(String sentence) {
        // Ignore leading and trailing whitespace.
        String cleaned = sentence.trim();
        if (cleaned.isEmpty()) {
            return "";
        }

        // Split on one or more whitespace characters.
        String[] words = cleaned.split("\\s+");
        String longest = words[0];
        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String sentence = input.nextLine();
            String longest = findLongestWord(sentence);
            if (longest.isEmpty()) {
                System.out.println("No words found.");
            } else {
                System.out.println("Longest word: " + longest);
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
