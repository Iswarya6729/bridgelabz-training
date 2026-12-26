package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate simple interest through a reusable method.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class SimpleInterest {
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        final double PERCENT_DIVISOR = 100.0;
        if (!Double.isFinite(principal) || !Double.isFinite(rate)
                || !Double.isFinite(time) || principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Use finite, nonnegative values.");
        }
        double interest = principal * rate * time / PERCENT_DIVISOR;
        return interest;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter principal, rate and time: ");
            double principal = input.nextDouble();
            double rate = input.nextDouble();
            double time = input.nextDouble();
            double interest = calculateSimpleInterest(principal, rate, time);
            System.out.println("The Simple Interest is " + interest + " for Principal "
                    + principal + ", Rate of Interest " + rate + " and Time " + time);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
