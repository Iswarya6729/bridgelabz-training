package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate factor properties and special number classifications.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberCheckerFactors {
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

    public static int findGreatestFactor(int[] factors) {
        int greatest = factors[0];
        for (int factor : factors) {
            greatest = Math.max(greatest, factor);
        }
        return greatest;
    }

    // Cube each factor, then multiply without losing integer precision.
    public static java.math.BigInteger productCubedFactors(int[] factors) {
        java.math.BigInteger product = java.math.BigInteger.ONE;
        for (int factor : factors) {
            // Math.pow is the requested cube operation; small cubes are exact.
            double cube = Math.pow(factor, 3);
            java.math.BigInteger exactCube = factor <= 200000
                    ? java.math.BigInteger.valueOf((long) cube)
                    : java.math.BigInteger.valueOf(factor).pow(3);
            product = product.multiply(exactCube);
        }
        return product;
    }

    public static long sumProperFactors(int number, int[] factors) {
        return sumFactors(factors) - number;
    }

    public static boolean isPerfect(int number, int[] factors) {
        return sumProperFactors(number, factors) == number;
    }

    public static boolean isAbundant(int number, int[] factors) {
        return sumProperFactors(number, factors) > number;
    }

    public static boolean isDeficient(int number, int[] factors) {
        return sumProperFactors(number, factors) < number;
    }

    public static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    public static boolean isStrong(int number) {
        if (number < 0) {
            return false;
        }
        int original = number, sum = 0;
        do {
            int digit = number % 10;
            sum += factorial(digit);
            number /= 10;
        } while (number > 0);
        return sum == original;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter positive integer: ");
            int number = input.nextInt();
            int[] factors = findFactors(number);
            System.out.println("Factors: " + java.util.Arrays.toString(factors));
            System.out.println("Greatest factor: " + findGreatestFactor(factors));
            System.out.println("Sum: " + sumFactors(factors));
            System.out.println("Product: " + productFactors(factors));
            System.out.println("Product of cubes: " + productCubedFactors(factors));
            System.out.println("Perfect: " + isPerfect(number, factors));
            System.out.println("Abundant: " + isAbundant(number, factors));
            System.out.println("Deficient: " + isDeficient(number, factors));
            System.out.println("Strong: " + isStrong(number));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
