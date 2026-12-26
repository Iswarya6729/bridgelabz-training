package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Reverse and compare digits and check palindrome and duck number.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberCheckerPalindrome {
    // Count zero as a single digit.
    public static int countDigits(long number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be nonnegative.");
        }
        int count = 1;
        while (number >= 10) {
            count++;
            number /= 10;
        }
        return count;
    }

    // Extract digits from right to left into their original order.
    public static int[] getDigits(long number, int count) {
        if (count != countDigits(number)) {
            throw new IllegalArgumentException("Incorrect digit count.");
        }
        int[] digits = new int[count];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = (int) (number % 10);
            number /= 10;
        }
        return digits;
    }

    // A duck number contains a zero digit within a positive number.
    public static boolean isDuckNumber(int[] digits) {
        if (digits.length == 0 || digits[0] == 0) {
            return false;
        }
        for (int digit : digits) {
            if (digit == 0) {
                return true;
            }
        }
        return false;
    }

    public static int[] reverseDigits(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < reversed.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    public static boolean compareArrays(int[] first, int[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindrome(int[] digits) {
        return compareArrays(digits, reverseDigits(digits));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a nonnegative whole number: ");
            long number = input.nextLong();
            int[] digits = getDigits(number, countDigits(number));
            int[] reversed = reverseDigits(digits);
            System.out.println("Digits: " + java.util.Arrays.toString(digits));
            System.out.println("Reversed: " + java.util.Arrays.toString(reversed));
            System.out.println("Palindrome: " + isPalindrome(digits));
            System.out.println("Duck number: " + isDuckNumber(digits));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
