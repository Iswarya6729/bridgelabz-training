package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate team BMI and lab status.
 * String Lab - Level 3, Practice 1.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class TeamBmiTable {
    public static String findStatus(double bmi) {
        final double NORMAL = 18.5, OVERWEIGHT = 25.0, OBESE = 40.0;
        if (bmi < NORMAL) {
            return "Underweight";
        }
        if (bmi < OVERWEIGHT) {
            return "Normal";
        }
        if (bmi < OBESE) {
            return "Overweight";
        }
        return "Obese";
    }

    public static double calculateBmi(double weightKg, double heightCm) {
        final double CM_PER_METER = 100.0;
        if (!Double.isFinite(weightKg) || !Double.isFinite(heightCm)
                || weightKg <= 0 || heightCm <= 0) {
            throw new IllegalArgumentException(
                    "Height and weight must be positive finite values.");
        }
        double heightM = heightCm / CM_PER_METER;
        double bmi = weightKg / (heightM * heightM);
        if (!Double.isFinite(bmi) || bmi <= 0) {
            throw new IllegalArgumentException("BMI is outside the numeric range.");
        }
        return bmi;
    }

    public static String[][] createReport(double[][] people) {
        String[][] report = new String[people.length][4];
        for (int i = 0; i < people.length; i++) {
            double weight = people[i][0], height = people[i][1];
            double bmi = calculateBmi(weight, height);
            report[i][0] = String.format(java.util.Locale.ROOT, "%.2f", height);
            report[i][1] = String.format(java.util.Locale.ROOT, "%.2f", weight);
            report[i][2] = String.format(java.util.Locale.ROOT, "%.2f", bmi);
            report[i][3] = findStatus(bmi);
        }
        return report;
    }

    public static void displayReport(String[][] report) {
        System.out.printf("%-14s %-14s %-10s %s%n",
                "Height (cm)", "Weight (kg)", "BMI", "Lab status");
        for (String[] row : report) {
            System.out.printf("%-14s %-14s %-10s %s%n", row[0], row[1], row[2], row[3]);
        }
    }

    private static void run(Scanner input) {
        final int TEAM_SIZE = 10, COLUMNS = 2;
        double[][] people = new double[TEAM_SIZE][COLUMNS];
        for (int i = 0; i < people.length; i++) {
            System.out.print("Enter weight (kg) and height (cm): ");
            people[i][0] = input.nextDouble();
            people[i][1] = input.nextDouble();
        }
        String[][] report = createReport(people);
        displayReport(report);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.ROOT)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
