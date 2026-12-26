package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check collinearity using slopes and triangle area.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class CollinearPoints {
    // Cross-multiplication compares slopes without dividing by zero.
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2,
                                              double x3, double y3) {
        final double EPSILON = 1e-9;
        double left = (y2 - y1) * (x3 - x1);
        double right = (y3 - y1) * (x2 - x1);
        double scale = Math.max(1, Math.max(Math.abs(left), Math.abs(right)));
        return Math.abs(left - right) <= EPSILON * scale;
    }

    public static double calculateTriangleArea(double x1, double y1, double x2, double y2,
                                               double x3, double y3) {
        final double HALF = 0.5;
        // Equivalent to the expanded shoelace formula, with first point as origin.
        double twiceArea = (x2 - x1) * (y3 - y1) - (x3 - x1) * (y2 - y1);
        return HALF * Math.abs(twiceArea);
    }

    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2,
                                             double x3, double y3) {
        final double EPSILON = 1e-9;
        double area = calculateTriangleArea(x1, y1, x2, y2, x3, y3);
        double scale = Math.max(1, Math.max(Math.abs((x2 - x1) * (y3 - y1)),
                Math.abs((x3 - x1) * (y2 - y1))));
        return area <= 0.5 * EPSILON * scale;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter x1 y1 x2 y2 x3 y3: ");
            double x1 = input.nextDouble(), y1 = input.nextDouble();
            double x2 = input.nextDouble(), y2 = input.nextDouble();
            double x3 = input.nextDouble(), y3 = input.nextDouble();
            if (!Double.isFinite(x1) || !Double.isFinite(y1)
                    || !Double.isFinite(x2) || !Double.isFinite(y2)
                    || !Double.isFinite(x3) || !Double.isFinite(y3)) {
                throw new IllegalArgumentException("Coordinates must be finite.");
            }
            System.out.println("Collinear by slope: " + areCollinearBySlope(x1, y1, x2, y2,
                    x3, y3));
            System.out.println("Triangle area: " + calculateTriangleArea(x1, y1, x2, y2, x3,
                    y3));
            System.out.println("Collinear by area: " + areCollinearByArea(x1, y1, x2, y2,
                    x3, y3));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
