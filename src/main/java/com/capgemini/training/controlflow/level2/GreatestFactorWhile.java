package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Find greatest proper factor using a while loop.
 * Control Flow - Level 2, Practice 10.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Proper factors exist only for integers greater than one.
        if (number <= 1) {
            System.out.println("Enter an integer greater than 1.");
            return;
        }
        int greatestFactor = 1;

        // Search backward and stop at the first divisor.
        int counter = number - 1;
        while (counter >= 1) {
            if (number % counter == 0) {
                greatestFactor = counter;
                break;
            }
            counter--;
        }

        // Display the greatest proper factor.
        System.out.println("Greatest factor = " + greatestFactor);
    }
}
