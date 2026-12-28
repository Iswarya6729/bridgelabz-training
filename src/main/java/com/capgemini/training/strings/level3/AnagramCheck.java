package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check anagrams using character frequencies.
 * String Lab - Level 3, Practice 8.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class AnagramCheck {
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        final int CHARACTER_RANGE = Character.MAX_VALUE + 1;
        int[] firstCounts = new int[CHARACTER_RANGE];
        int[] secondCounts = new int[CHARACTER_RANGE];
        for (int i = 0; i < first.length(); i++) {
            firstCounts[first.charAt(i)]++;
            secondCounts[second.charAt(i)]++;
        }
        for (int i = 0; i < firstCounts.length; i++) {
            if (firstCounts[i] != secondCounts[i]) {
                return false;
            }
        }
        return true;
    }

    private static void run(Scanner input) {
        System.out.print("Enter first text: ");
        String first = input.nextLine();
        System.out.print("Enter second text: ");
        String second = input.nextLine();
        boolean result = areAnagrams(first, second);
        System.out.println("Anagrams: " + result);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
