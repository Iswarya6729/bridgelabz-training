package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find digit sums Harshad status and frequency.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberCheckerFrequency {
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

    public static int sumArray(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

    public static int sumSquaredDigits(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += (int) Math.pow(digit, 2);
        }
        return sum;
    }

    public static boolean isHarshadNumber(long number, int[] digits) {
        int sum = sumArray(digits);
        return number > 0 && sum != 0 && number % sum == 0;
    }

    public static int[][] findDigitFrequency(int[] digits) {
        final int BASE = 10, COLUMN_COUNT = 2;
        int[][] frequency = new int[BASE][COLUMN_COUNT];
        for (int i = 0; i < frequency.length; i++) {
            frequency[i][0] = i;
        }
        for (int digit : digits) {
            frequency[digit][1]++;
        }
        return frequency;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a nonnegative whole number: ");
            long number = input.nextLong();
            int[] digits = getDigits(number, countDigits(number));
            System.out.println("Digit sum: " + sumArray(digits));
            System.out.println("Sum of squared digits: " + sumSquaredDigits(digits));
            System.out.println("Harshad number: " + isHarshadNumber(number, digits));
            for (int[] row : findDigitFrequency(digits)) {
                System.out.println("Digit " + row[0] + ": " + row[1]);
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
