package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class PrimeNumberChecker {
    public static boolean isPrime(int number) {
        if (number <= 1) {
            return false;
        }

        // Check factors up to the square root without integer overflow.
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            int number = input.nextInt();
            boolean prime = isPrime(number);
            System.out.println("Prime: " + prime);
        } catch (NoSuchElementException exception) {
            System.err.println("Invalid input: enter an integer.");
        }
    }
}
