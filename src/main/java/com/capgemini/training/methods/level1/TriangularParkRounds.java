package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate complete rounds needed to cover five kilometres.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class TriangularParkRounds {
    public static double calculateRounds(double side1, double side2, double side3) {
        final double DISTANCE_METERS = 5000.0;
        if (!(side1 > 0 && side2 > 0 && side3 > 0)
                || !Double.isFinite(side1 + side2 + side3)
                || side1 + side2 <= side3 || side2 + side3 <= side1
                || side1 + side3 <= side2) {
            throw new IllegalArgumentException("Enter valid triangle sides.");
        }
        double perimeter = side1 + side2 + side3;
        double rounds = DISTANCE_METERS / perimeter;
        return rounds;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter three sides in metres: ");
            double side1 = input.nextDouble();
            double side2 = input.nextDouble();
            double side3 = input.nextDouble();
            double rounds = calculateRounds(side1, side2, side3);
            double completeRounds = Math.ceil(rounds);
            System.out.printf(java.util.Locale.US, "Exact rounds: %.2f%n", rounds);
            System.out.printf(java.util.Locale.US, "Complete rounds: %.0f%n", completeRounds);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
