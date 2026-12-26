package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Distribute chocolates equally.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class ChocolateDistribution {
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
            System.out.print("Enter chocolates and children: ");
            int chocolates = input.nextInt();
            int children = input.nextInt();
            if (chocolates < 0 || children <= 0) {
                throw new IllegalArgumentException(
                        "Use nonnegative chocolates and positive children.");
            }
            int[] result = findRemainderAndQuotient(chocolates, children);
            System.out.println("Chocolates per child: " + result[1]);
            System.out.println("Remaining chocolates: " + result[0]);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
