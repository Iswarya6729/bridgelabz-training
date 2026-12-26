package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Compute remainder and quotient.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class QuotientRemainder {
    // Return remainder first and quotient second, as indicated by the method name.
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        if (divisor == 0 || (number == Integer.MIN_VALUE && divisor == -1)) {
            throw new IllegalArgumentException("Invalid division.");
        }
        int remainder = number % divisor;
        int quotient = number / divisor;
        return new int[]{remainder, quotient};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter dividend and divisor: ");
            int number = input.nextInt();
            int divisor = input.nextInt();
            int[] result = findRemainderAndQuotient(number, divisor);
            System.out.println("Quotient: " + result[1]);
            System.out.println("Remainder: " + result[0]);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
