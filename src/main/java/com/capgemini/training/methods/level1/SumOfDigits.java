package com.capgemini.training.methods.level1;

/**
 * Sum the digits of a random four-digit number.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class SumOfDigits {
    public static int get4DigitRandomNumber() {
        final int MIN_VALUE = 1000;
        final int RANGE = 9000;
        int number = MIN_VALUE + (int) (Math.random() * RANGE);
        return number;
    }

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

    public static void main(String[] args) {
        int number = get4DigitRandomNumber();
        int count = countDigits(number);
        int[] digits = getDigits(number, count);
        int sum = sumArray(digits);
        System.out.println("Random number: " + number);
        System.out.println("Digit count: " + count);
        System.out.println("Sum of Digits: " + sum);
    }
}
