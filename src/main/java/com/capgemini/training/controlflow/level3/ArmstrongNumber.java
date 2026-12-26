package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Check Armstrong number using sum of cubes.
 * Control Flow - Level 3, Practice 5.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Preserve the original input and accumulate digit cubes.
        int originalNumber = number;
        int sum = 0;
        final int DECIMAL_BASE = 10;

        // Extract each digit, cube it and remove it.
        while (originalNumber > 0) {
            int digit = originalNumber % DECIMAL_BASE;
            sum += digit * digit * digit;
            originalNumber /= DECIMAL_BASE;
        }

        // Use the cube-based definition specified in the exercise.
        boolean isArmstrong = number >= 0 && sum == number;
        if (isArmstrong) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }
    }
}
