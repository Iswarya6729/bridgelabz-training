package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ToggleCase {
    public static String toggleCase(String text) {
        StringBuilder result = new StringBuilder();

        // Change letter case and preserve other characters.
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (Character.isUpperCase(letter)) {
                letter = Character.toLowerCase(letter);
            } else if (Character.isLowerCase(letter)) {
                letter = Character.toUpperCase(letter);
            }
            result.append(letter);
        }
        return result.toString();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            String result = toggleCase(text);
            System.out.println("Toggled string: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
