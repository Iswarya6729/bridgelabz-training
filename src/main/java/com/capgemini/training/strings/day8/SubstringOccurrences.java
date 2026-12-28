package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class SubstringOccurrences {
    public static int countOccurrences(String text, String substring) {
        if (substring.isEmpty()) {
            throw new IllegalArgumentException("Substring cannot be empty.");
        }

        int count = 0;
        int lastStart = text.length() - substring.length();

        // Check every possible start, including overlapping matches.
        for (int i = 0; i <= lastStart; i++) {
            if (text.startsWith(substring, i)) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            System.out.print("Enter the substring: ");
            String substring = input.nextLine();
            int count = countOccurrences(text, substring);
            System.out.println("Occurrences: " + count);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
