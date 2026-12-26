package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Convert yards feet inches metres and centimetres.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class UnitConvertorLength {
    public static double convertYardsToFeet(double yards) {
        final double FACTOR = 3;
        double result = yards * FACTOR;
        return result;
    }

    public static double convertFeetToYards(double feet) {
        final double FACTOR = 0.333333;
        double result = feet * FACTOR;
        return result;
    }

    public static double convertMetersToInches(double meters) {
        final double FACTOR = 39.3701;
        double result = meters * FACTOR;
        return result;
    }

    public static double convertInchesToMeters(double inches) {
        final double FACTOR = 0.0254;
        double result = inches * FACTOR;
        return result;
    }

    public static double convertInchesToCentimeters(double inches) {
        final double FACTOR = 2.54;
        double result = inches * FACTOR;
        return result;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a value to convert: ");
            double value = input.nextDouble();
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Enter a finite value.");
            }
            System.out.printf(java.util.Locale.US, "Yards to feet: %.6f%n",
                    convertYardsToFeet(value));
            System.out.printf(java.util.Locale.US, "Feet to yards: %.6f%n",
                    convertFeetToYards(value));
            System.out.printf(java.util.Locale.US, "Meters to inches: %.6f%n",
                    convertMetersToInches(value));
            System.out.printf(java.util.Locale.US, "Inches to meters: %.6f%n",
                    convertInchesToMeters(value));
            System.out.printf(java.util.Locale.US, "Inches to cm: %.6f%n",
                    convertInchesToCentimeters(value));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
