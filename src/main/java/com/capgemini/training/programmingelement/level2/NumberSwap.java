package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Swaps two input numbers using a temporary variable.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class NumberSwap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number1: ");
        double number1 = input.nextDouble();
        System.out.print("Enter number2: ");
        double number2 = input.nextDouble();
        input.close();

        // Save the first value before replacing it.
        double temporary = number1;
        number1 = number2;
        number2 = temporary;

        System.out.println(
                "The swapped numbers are " +
                number1 +
                " and " +
                number2);
    }
}
