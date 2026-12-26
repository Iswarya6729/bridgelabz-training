package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Calculate power using a while loop.
 * Control Flow - Level 2, Practice 14.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class PowerWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive base and nonnegative exponent: ");
        int number = input.nextInt();
        int power = input.nextInt();
        input.close();

        // A nonnegative exponent permits the identity value for power zero.
        if (number <= 0 || power < 0) {
            System.out.println("Invalid base or exponent.");
            return;
        }
        long result = 1;

        // Multiply once per exponent, checking for long overflow.
        int counter = 0;
        while (counter < power) {
            if (result > Long.MAX_VALUE / number) {
                System.out.println("Result exceeds the supported range.");
                return;
            }
            result *= number;
            counter++;
        }

        // Display the computed power.
        System.out.println(number + " ^ " + power + " = " + result);
    }
}
