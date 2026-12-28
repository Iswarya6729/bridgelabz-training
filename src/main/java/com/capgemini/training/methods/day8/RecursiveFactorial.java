package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class RecursiveFactorial {
    private static final int MAX_NUMBER = 20;

    public static int readNumber(Scanner input) {
        System.out.print("Enter a non-negative integer (0 to 20): ");
        return input.nextInt();
    }

    public static long factorial(int number) {
        if (number < 0 || number > MAX_NUMBER) {
            throw new IllegalArgumentException("Enter 0 to 20.");
        }
        // Base case: 0! and 1! are both equal to 1.
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void displayResult(int number, long result) {
        System.out.println(number + "! = " + result);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int number = readNumber(input);
            long result = factorial(number);
            displayResult(number, result);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}
