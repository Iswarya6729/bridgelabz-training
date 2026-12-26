package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculate BMI and classify using the supplied exercise table.
 * Control Flow - Level 3, Practice 7.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class BmiCalculator {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter weight in kg and height in cm: ");
        double weight = input.nextDouble();
        double heightCm = input.nextDouble();
        input.close();

        // Height and weight must be positive.
        if (weight <= 0 || heightCm <= 0) {
            System.out.println("Weight and height must be positive.");
            return;
        }

        // Convert centimeters to meters and calculate BMI.
        final double CM_PER_METER = 100.0;
        double height = heightCm / CM_PER_METER;
        double bmi = weight / (height * height);
        final double ROUNDING_SCALE = 10.0;
        double roundedBmi = Math.round(bmi * ROUNDING_SCALE) / ROUNDING_SCALE;
        String status;

        // Use the one-decimal thresholds in the provided lab table.
        final double UNDERWEIGHT_MAX = 18.4;
        final double NORMAL_MAX = 24.9;
        final double OVERWEIGHT_MAX = 39.9;
        if (roundedBmi <= UNDERWEIGHT_MAX) {
            status = "Underweight";
        } else if (roundedBmi <= NORMAL_MAX) {
            status = "Normal";
        } else if (roundedBmi <= OVERWEIGHT_MAX) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        // Display the computed value and lab classification.
        System.out.println("BMI = " + roundedBmi);
        System.out.println("Status = " + status);
    }
}
