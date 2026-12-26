package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check duck and Armstrong numbers and digit extremes.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberCheckerDigits {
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

    public static boolean isArmstrongNumber(long number, int[] digits) {
        long sum = 0;
        for (int digit : digits) {
            // Stop if adding this power would exceed the original number.
            long power = 1;
            for (int i = 0; i < digits.length; i++) {
                power *= digit;
            }
            if (power > number - sum) {
                return false;
            }
            sum += power;
        }
        return sum == number;
    }

    // Second largest means a distinct value; the sentinel means no second value.
    public static int[] findLargestDigits(int[] digits) {
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int digit : digits) {
            if (digit > largest) {
                second = largest;
                largest = digit;
            } else if (digit < largest && digit > second) {
                second = digit;
            }
        }
        return new int[]{largest, second};
    }

    public static int[] findSmallestDigits(int[] digits) {
        int smallest = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int digit : digits) {
            if (digit < smallest) {
                second = smallest;
                smallest = digit;
            } else if (digit > smallest && digit < second) {
                second = digit;
            }
        }
        return new int[]{smallest, second};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a nonnegative whole number: ");
            long number = input.nextLong();
            int[] digits = getDigits(number, countDigits(number));
            int[] largest = findLargestDigits(digits);
            int[] smallest = findSmallestDigits(digits);
            System.out.println("Digits: " + java.util.Arrays.toString(digits));
            System.out.println("Duck number: " + isDuckNumber(digits));
            System.out.println("Armstrong number: " + isArmstrongNumber(number, digits));
            System.out.println("Largest: " + largest[0]);
            System.out.println("Second largest: " + (largest[1] == Integer.MIN_VALUE
                    ? "N/A" : largest[1]));
            System.out.println("Smallest: " + smallest[0]);
            System.out.println("Second smallest: " + (smallest[1] == Integer.MAX_VALUE
                    ? "N/A" : smallest[1]));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
