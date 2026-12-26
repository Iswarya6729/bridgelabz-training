package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Check whether an integer is prime.
 * Control Flow - Level 3, Practice 4.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class PrimeNumber {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Only integers greater than one can be prime.
        boolean isPrime = number > 1;

        // Check potential divisors smaller than the number.
        if (isPrime) {
            for (int divisor = 2; divisor < number; divisor++) {
                if (number % divisor == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display the result.
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }
    }
}
