package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class CountVowelsAndConsonants {
    public static int[] countLetters(String text) {
        int vowels = 0;
        int consonants = 0;
        String vowelLetters = "aeiou";

        // Convert each character to lowercase and classify English letters.
        for (int i = 0; i < text.length(); i++) {
            char letter = Character.toLowerCase(text.charAt(i));
            if (letter >= 'a' && letter <= 'z') {
                if (vowelLetters.indexOf(letter) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            // Pass the input to the method and use the returned counts.
            int[] counts = countLetters(text);
            System.out.println("Vowels: " + counts[0]);
            System.out.println("Consonants: " + counts[1]);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
