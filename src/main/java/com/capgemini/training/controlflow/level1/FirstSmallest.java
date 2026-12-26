package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check whether the first number is smallest.
 * Control Flow - Level 1, Practice 2.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class FirstSmallest {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        input.close();

        // Compare the first number against both other numbers.
        boolean isFirstSmallest = number1 <= number2 && number1 <= number3;

        // Display whether the first number is a minimum.
        System.out.println("Is the first number the smallest? " + isFirstSmallest);
    }
}
