package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class GcdLcmCalculator {
    public static long calculateGcd(int first, int second) {
        // Convert to long before taking the absolute value.
        long a = Math.abs((long) first);
        long b = Math.abs((long) second);
        // Euclid's algorithm repeatedly uses the remainder.
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static long calculateLcm(int first, int second) {
        if (first == 0 || second == 0) {
            return 0;
        }
        long gcd = calculateGcd(first, second);
        return Math.abs(((long) first / gcd) * second);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two integers: ");
            int first = input.nextInt();
            int second = input.nextInt();
            long gcd = calculateGcd(first, second);
            long lcm = calculateLcm(first, second);
            System.out.println("GCD: " + gcd);
            System.out.println("LCM: " + lcm);
        } catch (NoSuchElementException exception) {
            System.err.println("Invalid input: enter two integers.");
        }
    }
}
