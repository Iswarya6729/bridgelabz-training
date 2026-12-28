package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ReplaceWord {
    private static boolean isWordCharacter(char letter) {
        return Character.isLetterOrDigit(letter) || letter == '_';
    }

    public static String replaceWord(String sentence, String oldWord,
                                     String newWord) {
        if (oldWord.isEmpty()) {
            throw new IllegalArgumentException("Old word cannot be empty.");
        }
        StringBuilder result = new StringBuilder();
        int index = 0;
        while (index < sentence.length()) {
            int end = index + oldWord.length();
            // Replace only complete words; preserve spaces and punctuation.
            boolean leftBoundary = index == 0
                    || !isWordCharacter(sentence.charAt(index - 1));
            boolean rightBoundary = end <= sentence.length()
                    && (end == sentence.length()
                    || !isWordCharacter(sentence.charAt(end)));
            if (leftBoundary && rightBoundary
                    && sentence.startsWith(oldWord, index)) {
                result.append(newWord);
                index = end;
            } else {
                result.append(sentence.charAt(index));
                index++;
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String sentence = input.nextLine();
            System.out.print("Enter the word to replace: ");
            String oldWord = input.nextLine();
            System.out.print("Enter the replacement: ");
            String newWord = input.nextLine();
            String result = replaceWord(sentence, oldWord, newWord);
            System.out.println("Modified sentence: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
