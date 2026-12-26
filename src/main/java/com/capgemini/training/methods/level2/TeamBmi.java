package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Populate BMI and lab classification for ten people.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class TeamBmi {
    private static final int WEIGHT = 0, HEIGHT = 1, BMI = 2;

    public static void calculateBmi(double[][] people) {
        final double CM_PER_METER = 100.0;
        for (double[] person : people) {
            double weight = person[WEIGHT];
            double height = person[HEIGHT] / CM_PER_METER;
            if (!(weight > 0 && height > 0) || !Double.isFinite(weight)
                    || !Double.isFinite(height)) {
                throw new IllegalArgumentException("Weight and height must be positive.");
            }
            double bmi = weight / (height * height);
            if (!Double.isFinite(bmi) || bmi <= 0) {
                throw new IllegalArgumentException("BMI is outside the numeric range.");
            }
            person[BMI] = bmi;
        }
    }

    // Use the classification thresholds in the supplied lab table.
    public static String[] findBmiStatuses(double[][] people) {
        final double NORMAL = 18.5, OVERWEIGHT = 25.0, OBESE = 40.0;
        String[] statuses = new String[people.length];
        for (int i = 0; i < people.length; i++) {
            double bmi = people[i][BMI];
            if (bmi < NORMAL) {
                statuses[i] = "Underweight";
            } else if (bmi < OVERWEIGHT) {
                statuses[i] = "Normal";
            } else if (bmi < OBESE) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            final int TEAM_SIZE = 10, COLUMN_COUNT = 3;
            double[][] people = new double[TEAM_SIZE][COLUMN_COUNT];
            for (int i = 0; i < people.length; i++) {
                System.out.print("Enter weight in kg and height in cm: ");
                people[i][WEIGHT] = input.nextDouble();
                people[i][HEIGHT] = input.nextDouble();
            }
            calculateBmi(people);
            String[] statuses = findBmiStatuses(people);
            System.out.println("Weight\tHeight (cm)\tBMI\tLab status");
            for (int i = 0; i < people.length; i++) {
                double[] person = people[i];
                System.out.printf(java.util.Locale.US, "%.2f\t%.2f\t%.2f\t%s%n",
                        person[WEIGHT], person[HEIGHT], person[BMI], statuses[i]);
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
