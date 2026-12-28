package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check palindrome using three approaches.
 * String Lab - Level 3, Practice 7.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class PalindromeCheck {
    public static boolean isPalindromeLoop(String text) {
        int start = 0, end = text.length() - 1;
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    public static char[] reverseCharacters(String text) {
        char[] reversed = new char[text.length()];
        for (int i = 0; i < reversed.length; i++) {
            reversed[i] = text.charAt(reversed.length - 1 - i);
        }
        return reversed;
    }

    public static boolean isPalindromeArray(String text) {
        return java.util.Arrays.equals(text.toCharArray(), reverseCharacters(text));
    }

    private static void run(Scanner input) {
        final int MAX_RECURSIVE_TEXT_LENGTH = 1000;
        System.out.print("Enter text: ");
        String text = input.nextLine();
        if (text.length() > MAX_RECURSIVE_TEXT_LENGTH) {
            throw new IllegalArgumentException("Enter at most 1000 characters for recursion.");
        }
        boolean loop = isPalindromeLoop(text);
        boolean recursive = isPalindromeRecursive(text, 0, text.length() - 1);
        boolean array = isPalindromeArray(text);
        System.out.println("Loop: " + loop);
        System.out.println("Recursive: " + recursive);
        System.out.println("Array: " + array);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
