package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * FizzBuzz using a while loop.
 * Control Flow - Level 2, Practice 5.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number: ");
        int number = input.nextInt();
        input.close();

        // Reject values outside the natural-number range.
        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }

        // Multiples of both divisors must be checked before either alone.
        final int FIZZ_DIVISOR = 3;
        final int BUZZ_DIVISOR = 5;
        long counter = 1;
        while (counter <= number) {
            if (counter % FIZZ_DIVISOR == 0 && counter % BUZZ_DIVISOR == 0) {
                System.out.println("FizzBuzz");
            } else if (counter % FIZZ_DIVISOR == 0) {
                System.out.println("Fizz");
            } else if (counter % BUZZ_DIVISOR == 0) {
                System.out.println("Buzz");
            } else {
                System.out.println(counter);
            }
            counter++;
        }
    }
}
