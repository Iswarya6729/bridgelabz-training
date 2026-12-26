package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check prime neon spy automorphic and buzz numbers.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberCheckerSpecial {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; (long) i * i <= number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isNeon(int number) {
        if (number < 0) {
            return false;
        }
        long square = (long) number * number;
        long sum = 0;
        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }
        return sum == number;
    }

    public static boolean isSpy(int number) {
        if (number < 0) {
            return false;
        }
        int sum = 0, product = 1;
        do {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        } while (number > 0);
        return sum == product;
    }

    public static boolean isAutomorphic(int number) {
        if (number < 0) {
            return false;
        }
        long square = (long) number * number;
        long modulus = 10;
        int temp = number;
        while (temp >= 10) {
            modulus *= 10;
            temp /= 10;
        }
        return square % modulus == number;
    }

    public static boolean isBuzz(int number) {
        final int DIVISOR = 7;
        return number > 0 && (number % DIVISOR == 0 || number % 10 == DIVISOR);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a nonnegative integer: ");
            int number = input.nextInt();
            if (number < 0) {
                throw new IllegalArgumentException("Number must be nonnegative.");
            }
            System.out.println("Prime: " + isPrime(number));
            System.out.println("Neon: " + isNeon(number));
            System.out.println("Spy: " + isSpy(number));
            System.out.println("Automorphic: " + isAutomorphic(number));
            System.out.println("Buzz: " + isBuzz(number));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
