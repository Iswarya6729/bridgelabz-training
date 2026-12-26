package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Compute distance and equation of a line.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class EuclideanDistance {
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1, dy = y2 - y1;
        double distance = Math.sqrt(Math.pow(dx, 2) + Math.pow(dy, 2));
        return distance;
    }

    // An infinite slope represents a vertical line, with x in the second slot.
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        if (x1 == x2 && y1 == y2) {
            throw new IllegalArgumentException(
                    "Identical points do not define a unique line.");
        }
        if (x1 == x2) {
            return new double[]{Double.POSITIVE_INFINITY, x1};
        }
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;
        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter x1 y1 x2 y2: ");
            double x1 = input.nextDouble(), y1 = input.nextDouble();
            double x2 = input.nextDouble(), y2 = input.nextDouble();
            if (!Double.isFinite(x1) || !Double.isFinite(y1)
                    || !Double.isFinite(x2) || !Double.isFinite(y2)) {
                throw new IllegalArgumentException("Coordinates must be finite.");
            }
            double distance = calculateDistance(x1, y1, x2, y2);
            System.out.println("Distance: " + distance);
            double[] equation = findLineEquation(x1, y1, x2, y2);
            if (Double.isInfinite(equation[0])) {
                System.out.println("Vertical line: x = " + equation[1]);
            } else {
                System.out.println("Slope: " + equation[0]);
                System.out.println("Y-intercept: " + equation[1]);
                System.out.printf(java.util.Locale.US, "y = %.6f*x %+.6f%n", equation[0],
                        equation[1]);
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
