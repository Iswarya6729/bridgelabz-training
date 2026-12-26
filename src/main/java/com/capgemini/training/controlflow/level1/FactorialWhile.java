package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Calculate factorial using a while loop.
 * Control Flow - Level 1, Practice 14.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class FactorialWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Limit the input so the factorial fits in a Java long.
        final int MAX_FACTORIAL = 20;
        if (number < 1 || number > MAX_FACTORIAL) {
            System.out.println("Enter a positive integer from 1 to 20.");
            return;
        }
        long factorial = 1;

        // Multiply the integers from one through the input.
        int counter = 1;
        while (counter <= number) {
            factorial *= counter;
            counter++;
        }

        // Display the computed factorial.
        System.out.println("Factorial of " + number + " = " + factorial);
    }
}
