package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Count the digits in an integer.
 * Control Flow - Level 3, Practice 6.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class DigitCount {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Keep a copy so the original number is available for display.
        int remainingNumber = number;
        int count = 0;
        final int DECIMAL_BASE = 10;

        // Zero has one digit. Repeated division also handles negatives.
        if (remainingNumber == 0) {
            count = 1;
        } else {
            while (remainingNumber != 0) {
                remainingNumber /= DECIMAL_BASE;
                count++;
            }
        }

        // Display the number of digits, excluding any minus sign.
        System.out.println("Number of digits = " + count);
    }
}
