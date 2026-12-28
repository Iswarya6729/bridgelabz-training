package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class AnagramStrings {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        // Add frequencies from the first string and subtract the second.
        int[] counts = new int[Character.MAX_VALUE + 1];
        for (int i = 0; i < first.length(); i++) {
            counts[first.charAt(i)]++;
            counts[second.charAt(i)]--;
        }

        // Anagrams have the same frequency for every character.
        for (int count : counts) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first string: ");
            String first = input.nextLine();
            System.out.print("Enter second string: ");
            String second = input.nextLine();
            boolean result = areAnagrams(first, second);
            System.out.println("Anagrams: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
