package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class PalindromeChecker {
    public static String readText(Scanner input) {
        System.out.print("Enter a word or phrase: ");
        return input.nextLine();
    }

    public static boolean isPalindrome(String text) {
        StringBuilder cleaned = new StringBuilder();
        // Ignore spaces, punctuation and letter case for phrases.
        for (int i = 0; i < text.length(); i++) {
            char letter = text.charAt(i);
            if (Character.isLetterOrDigit(letter)) {
                cleaned.append(Character.toLowerCase(letter));
            }
        }
        int left = 0;
        int right = cleaned.length() - 1;
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void displayResult(boolean palindrome) {
        System.out.println("Palindrome: " + palindrome);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            String text = readText(input);
            boolean palindrome = isPalindrome(text);
            displayResult(palindrome);
        } catch (NoSuchElementException exception) {
            System.err.println("Invalid input: missing text.");
        }
    }
}
