package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Sum natural numbers with a loop.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NaturalSumLoop {
    public static long calculateNaturalSum(int number) {
        final int MAX_NUMBER = 10000000;
        if (number <= 0 || number > MAX_NUMBER) {
            throw new IllegalArgumentException("Enter 1 to " + MAX_NUMBER + ".");
        }
        long sum = 0;
        for (int i = 1; i <= number; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter natural number: ");
            int number = input.nextInt();
            long sum = calculateNaturalSum(number);
            System.out.println("Natural sum: " + sum);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
