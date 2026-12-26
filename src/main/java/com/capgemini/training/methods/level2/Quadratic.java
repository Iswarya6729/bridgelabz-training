package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find real roots of a quadratic equation.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class Quadratic {
    public static double[] findRoots(double a, double b, double c) {
        if (a == 0 || !Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c)) {
            throw new IllegalArgumentException("Finite coefficients and nonzero a required.");
        }
        // Correct discriminant: b squared minus 4ac.
        double delta = Math.pow(b, 2) - 4 * a * c;
        double denominator = 2 * a;
        if (delta < 0) {
            return new double[0];
        } else if (delta == 0) {
            return new double[]{-b / denominator};
        }
        double root1 = (-b + Math.sqrt(delta)) / denominator;
        double root2 = (-b - Math.sqrt(delta)) / denominator;
        return new double[]{root1, root2};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter coefficients a, b and c: ");
            double a = input.nextDouble();
            double b = input.nextDouble();
            double c = input.nextDouble();
            double[] roots = findRoots(a, b, c);
            System.out.println(roots.length == 0 ? "No real roots"
                    : "Roots: " + java.util.Arrays.toString(roots));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
