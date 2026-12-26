package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check which of three numbers is largest.
 * Control Flow - Level 1, Practice 3.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class LargestOfThree {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();
        input.close();

        // Each comparison allows ties for the largest value.
        boolean isFirstLargest = number1 >= number2 && number1 >= number3;
        boolean isSecondLargest = number2 >= number1 && number2 >= number3;
        boolean isThirdLargest = number3 >= number1 && number3 >= number2;

        // Display each comparison.
        System.out.println("Is the first number the largest? " + isFirstLargest);
        System.out.println("Is the second number the largest? " + isSecondLargest);
        System.out.println("Is the third number the largest? " + isThirdLargest);
    }
}
