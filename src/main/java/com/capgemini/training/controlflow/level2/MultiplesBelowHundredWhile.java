package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * List multiples below 100 using a while loop.
 * Control Flow - Level 2, Practice 13.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Multiples must be strictly below one hundred.
        final int UPPER_LIMIT = 100;
        if (number <= 0 || number >= UPPER_LIMIT) {
            System.out.println("Enter a positive integer below 100.");
            return;
        }

        // Search backward and skip values that are not multiples.
        int counter = UPPER_LIMIT - 1;
        while (counter >= 1) {
            if (counter % number == 0) {
                System.out.println(counter);
            }
            counter--;
        }
    }
}
