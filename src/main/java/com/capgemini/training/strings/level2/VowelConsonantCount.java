package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Count vowels and consonants.
 * String Lab - Level 2, Practice 5.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class VowelConsonantCount {
    public static String classifyCharacter(char character) {
        final int CASE_DIFFERENCE = 'a' - 'A';
        if (character >= 'A' && character <= 'Z') {
            character = (char) (character + CASE_DIFFERENCE);
        }
        if (character < 'a' || character > 'z') {
            return "Not a Letter";
        }
        if (character == 'a' || character == 'e' || character == 'i'
                || character == 'o' || character == 'u') {
            return "Vowel";
        }
        return "Consonant";
    }

    public static int[] countLetters(String text) {
        int vowels = 0, consonants = 0;
        for (int i = 0; i < text.length(); i++) {
            String type = classifyCharacter(text.charAt(i));
            if (type.equals("Vowel")) {
                vowels++;
            } else if (type.equals("Consonant")) {
                consonants++;
            }
        }
        return new int[]{vowels, consonants};
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        int[] counts = countLetters(text);
        System.out.println("Vowels: " + counts[0]);
        System.out.println("Consonants: " + counts[1]);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
