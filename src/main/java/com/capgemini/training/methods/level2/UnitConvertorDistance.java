package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Convert kilometres miles metres and feet.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class UnitConvertorDistance {
    public static double convertKmToMiles(double km) {
        final double FACTOR = 0.621371;
        double result = km * FACTOR;
        return result;
    }

    public static double convertMilesToKm(double miles) {
        final double FACTOR = 1.60934;
        double result = miles * FACTOR;
        return result;
    }

    public static double convertMetersToFeet(double meters) {
        final double FACTOR = 3.28084;
        double result = meters * FACTOR;
        return result;
    }

    public static double convertFeetToMeters(double feet) {
        final double FACTOR = 0.3048;
        double result = feet * FACTOR;
        return result;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a value to convert: ");
            double value = input.nextDouble();
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Enter a finite value.");
            }
            System.out.printf(java.util.Locale.US, "Km to miles: %.6f%n",
                    convertKmToMiles(value));
            System.out.printf(java.util.Locale.US, "Miles to km: %.6f%n",
                    convertMilesToKm(value));
            System.out.printf(java.util.Locale.US, "Meters to feet: %.6f%n",
                    convertMetersToFeet(value));
            System.out.printf(java.util.Locale.US, "Feet to meters: %.6f%n",
                    convertFeetToMeters(value));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
