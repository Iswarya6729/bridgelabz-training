package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class TemperatureConverter {
    public static double celsiusToFahrenheit(double celsius) {
        double result = celsius * 9.0 / 5.0 + 32.0;
        return result;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        double result = (fahrenheit - 32.0) * 5.0 / 9.0;
        return result;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.print("Choose an option: ");
            int choice = input.nextInt();
            System.out.print("Enter temperature: ");
            double temperature = input.nextDouble();
            if (!Double.isFinite(temperature)) {
                throw new IllegalArgumentException("Enter a finite value.");
            }
            double result;
            switch (choice) {
                case 1:
                    result = celsiusToFahrenheit(temperature);
                    System.out.println("Fahrenheit: " + result);
                    break;
                case 2:
                    result = fahrenheitToCelsius(temperature);
                    System.out.println("Celsius: " + result);
                    break;
                default:
                    throw new IllegalArgumentException("Choose 1 or 2.");
            }
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}
