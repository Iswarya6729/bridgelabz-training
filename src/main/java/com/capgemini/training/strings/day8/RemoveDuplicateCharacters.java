package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class RemoveDuplicateCharacters {
    public static String removeDuplicates(String text) {
        StringBuilder result = new StringBuilder();

        // Keep the first occurrence of each character.
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (result.indexOf(String.valueOf(letter)) == -1) {
                result.append(letter);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            String result = removeDuplicates(text);
            System.out.println("Modified string: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
