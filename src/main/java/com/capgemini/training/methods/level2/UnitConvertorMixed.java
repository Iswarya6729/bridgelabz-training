package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Convert temperatures masses and volumes.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class UnitConvertorMixed {
    public static double convertFahrenheitToCelsius(double fahrenheit) {
        final double OFFSET = 32;
        double result = (fahrenheit - OFFSET) * 5.0 / 9.0;
        return result;
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        final double OFFSET = 32;
        double result = celsius * 9.0 / 5.0 + OFFSET;
        return result;
    }

    public static double convertPoundsToKilograms(double pounds) {
        final double FACTOR = 0.453592;
        double result = pounds * FACTOR;
        return result;
    }

    public static double convertKilogramsToPounds(double kg) {
        final double FACTOR = 2.20462;
        double result = kg * FACTOR;
        return result;
    }

    public static double convertGallonsToLiters(double gallons) {
        final double FACTOR = 3.78541;
        double result = gallons * FACTOR;
        return result;
    }

    public static double convertLitersToGallons(double liters) {
        final double FACTOR = 0.264172;
        double result = liters * FACTOR;
        return result;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter a value to convert: ");
            double value = input.nextDouble();
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Enter a finite value.");
            }
            System.out.printf(java.util.Locale.US, "Fahrenheit to Celsius: %.6f%n",
                    convertFahrenheitToCelsius(value));
            System.out.printf(java.util.Locale.US, "Celsius to Fahrenheit: %.6f%n",
                    convertCelsiusToFahrenheit(value));
            System.out.printf(java.util.Locale.US, "Pounds to kg: %.6f%n",
                    convertPoundsToKilograms(value));
            System.out.printf(java.util.Locale.US, "Kg to pounds: %.6f%n",
                    convertKilogramsToPounds(value));
            System.out.printf(java.util.Locale.US, "Gallons to liters: %.6f%n",
                    convertGallonsToLiters(value));
            System.out.printf(java.util.Locale.US, "Liters to gallons: %.6f%n",
                    convertLitersToGallons(value));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
