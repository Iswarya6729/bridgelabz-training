package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Print multiplication table from six to nine.
 * Control Flow - Level 2, Practice 3.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class MultiplicationTableLevel2 {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Set the requested multiplication range.
        final int START_MULTIPLIER = 6;
        final int END_MULTIPLIER = 9;

        // Calculate and print each multiplication result.
        for (int multiplier = START_MULTIPLIER;
                multiplier <= END_MULTIPLIER; multiplier++) {
            long product = (long) number * multiplier;
            System.out.println(number + " * " + multiplier + " = " + product);
        }
    }
}
