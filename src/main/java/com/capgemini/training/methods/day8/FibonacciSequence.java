package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class FibonacciSequence {
    private static final int MAX_TERMS = 93;

    public static long[] generateSequence(int terms) {
        if (terms < 0 || terms > MAX_TERMS) {
            throw new IllegalArgumentException("Enter 0 to 93 terms.");
        }
        long[] sequence = new long[terms];
        if (terms > 1) {
            sequence[1] = 1;
        }
        // Each new term is the sum of the previous two terms.
        for (int i = 2; i < sequence.length; i++) {
            sequence[i] = sequence[i - 1] + sequence[i - 2];
        }
        return sequence;
    }

    public static void printSequence(int terms) {
        long[] sequence = generateSequence(terms);
        System.out.print("Fibonacci sequence:");
        for (long number : sequence) {
            System.out.print(" " + number);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of terms: ");
            int terms = input.nextInt();
            printSequence(terms);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}
