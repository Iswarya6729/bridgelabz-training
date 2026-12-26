package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find factors and their sum product and sum of squares.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class FactorOperations {
    // Count factors first so the second loop can fill an exactly sized array.
    public static int[] findFactors(int number) {
        final int MAX_NUMBER = 1000000;
        if (number <= 0 || number > MAX_NUMBER) {
            throw new IllegalArgumentException("Enter an integer from 1 to " + MAX_NUMBER);
        }
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index++] = i;
            }
        }
        return factors;
    }

    public static long sumFactors(int[] factors) {
        long sum = 0;
        for (int factor : factors) {
            sum += factor;
        }
        return sum;
    }

    // BigInteger avoids overflow for numbers that have many factors.
    public static java.math.BigInteger productFactors(int[] factors) {
        java.math.BigInteger product = java.math.BigInteger.ONE;
        for (int factor : factors) {
            product = product.multiply(java.math.BigInteger.valueOf(factor));
        }
        return product;
    }

    public static long sumSquaredFactors(int[] factors) {
        long sum = 0;
        for (int factor : factors) {
            sum += (long) Math.pow(factor, 2);
        }
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter positive integer: ");
            int number = input.nextInt();
            int[] factors = findFactors(number);
            System.out.println("Factors: " + java.util.Arrays.toString(factors));
            System.out.println("Sum: " + sumFactors(factors));
            System.out.println("Product: " + productFactors(factors));
            System.out.println("Sum of squares: " + sumSquaredFactors(factors));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
