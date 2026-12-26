package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate maximum handshakes.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class MaximumHandshakes {
    public static long calculateHandshakes(int numberOfStudents) {
        if (numberOfStudents < 0) {
            throw new IllegalArgumentException("Student count cannot be negative.");
        }
        final int PAIR_SIZE = 2;
        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / PAIR_SIZE;
        return handshakes;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter number of students: ");
            int numberOfStudents = input.nextInt();
            long handshakes = calculateHandshakes(numberOfStudents);
            System.out.println("Possible handshakes: " + handshakes);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
