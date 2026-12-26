package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Compare recursion with the natural-sum formula.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NaturalSumRecursive {
    public static long calculateRecursiveSum(int number) {
        final int MAX_RECURSION = 1000;
        if (number < 0 || number > MAX_RECURSION) {
            throw new IllegalArgumentException("Recursive range is 0 to " + MAX_RECURSION);
        }
        if (number == 0) {
            return 0;
        }
        long sum = number + calculateRecursiveSum(number - 1);
        return sum;
    }

    public static long calculateFormulaSum(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number cannot be negative.");
        }
        long sum = (long) number * (number + 1L) / 2;
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter natural number (1-1000): ");
            int number = input.nextInt();
            if (number <= 0) {
                throw new IllegalArgumentException("Enter a natural number.");
            }
            long recursiveSum = calculateRecursiveSum(number);
            long formulaSum = calculateFormulaSum(number);
            System.out.println("Recursive sum: " + recursiveSum);
            System.out.println("Formula sum: " + formulaSum);
            System.out.println("Results match: " + (recursiveSum == formulaSum));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
