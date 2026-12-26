package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate the lab wind chill formula.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class WindChill {
    public double calculateWindChill(double temperature, double windSpeed) {
        final double BASE = 35.74, TEMP_FACTOR = 0.6215;
        final double WIND_TEMP_FACTOR = 0.4275, WIND_FACTOR = 35.75;
        final double EXPONENT = 0.16;
        if (!Double.isFinite(temperature) || !Double.isFinite(windSpeed) || windSpeed < 0) {
            throw new IllegalArgumentException(
                    "Use finite temperature and nonnegative speed.");
        }
        double windChill = BASE + TEMP_FACTOR * temperature
                + (WIND_TEMP_FACTOR * temperature - WIND_FACTOR)
                * Math.pow(windSpeed, EXPONENT);
        return windChill;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter temperature (F) and wind speed (mph): ");
            double temperature = input.nextDouble();
            double windSpeed = input.nextDouble();
            WindChill calculator = new WindChill();
            double result = calculator.calculateWindChill(temperature, windSpeed);
            System.out.printf(java.util.Locale.US, "Wind chill: %.2f F%n", result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
