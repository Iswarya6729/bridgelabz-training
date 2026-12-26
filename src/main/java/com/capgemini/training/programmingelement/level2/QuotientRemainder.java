package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates the integer quotient and remainder.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class QuotientRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number1: ");
        int number1 = input.nextInt();
        System.out.print("Enter number2: ");
        int number2 = input.nextInt();
        input.close();

        if (number2 == 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Calculate the result for quotient remainder.
        int quotient = number1 / number2;
        int remainder = number1 % number2;

        System.out.println(
                "The quotient is " +
                quotient +
                " and remainder is " +
                remainder +
                " for " +
                number1 +
                " and " +
                number2);
    }
}
