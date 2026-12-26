package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check divisibility by five.
 * Control Flow - Level 1, Practice 1.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class DivisibleByFive {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // A zero remainder means the number is divisible by five.
        final int DIVISOR = 5;
        boolean isDivisible = number % DIVISOR == 0;

        // Display the Boolean result.
        System.out.println("Is the number " + number
                + " divisible by 5? " + isDivisible);
    }
}
