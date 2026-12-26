package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate sine cosine and tangent of an angle.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        if (!Double.isFinite(angle)) {
            throw new IllegalArgumentException("Angle must be finite.");
        }
        double radians = Math.toRadians(angle);
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        final double EPSILON = 1e-12;
        double tangent = Math.abs(cosine) < EPSILON ? Double.NaN : Math.tan(radians);
        return new double[]{sine, cosine, tangent};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter angle in degrees: ");
            double angle = input.nextDouble();
            TrigonometricFunctions calculator = new TrigonometricFunctions();
            double[] values = calculator.calculateTrigonometricFunctions(angle);
            System.out.printf(java.util.Locale.US, "Sine: %.6f%nCosine: %.6f%n", values[0],
                    values[1]);
            System.out.println("Tangent: " + (Double.isNaN(values[2])
                    ? "Undefined" : values[2]));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
