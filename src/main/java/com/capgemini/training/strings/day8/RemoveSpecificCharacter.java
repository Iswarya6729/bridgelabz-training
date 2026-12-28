package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class RemoveSpecificCharacter {
    public static String removeCharacter(String text, char unwanted) {
        StringBuilder result = new StringBuilder();

        // Append every character except the one to remove.
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (letter != unwanted) {
                result.append(letter);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            System.out.print("Enter a single character to remove: ");
            String selection = input.nextLine();
            if (selection.length() != 1) {
                throw new IllegalArgumentException("Enter exactly one character.");
            }
            char unwanted = selection.charAt(0);
            String result = removeCharacter(text, unwanted);
            System.out.println("Modified String: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
