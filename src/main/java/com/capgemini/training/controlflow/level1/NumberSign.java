package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check whether a number is positive, negative or zero.
 * Control Flow - Level 1, Practice 6.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class NumberSign {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Classify the number by comparing it with zero.
        String sign;
        if (number > 0) {
            sign = "Positive";
        } else if (number < 0) {
            sign = "Negative";
        } else {
            sign = "Zero";
        }

        // Display the classification.
        System.out.println(sign);
    }
}
