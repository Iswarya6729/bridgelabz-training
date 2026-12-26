package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates the laps needed to complete five kilometers around a park.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class ParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter side1: ");
        double side1 = input.nextDouble();
        System.out.print("Enter side2: ");
        double side2 = input.nextDouble();
        System.out.print("Enter side3: ");
        double side3 = input.nextDouble();
        input.close();

        if (side1 + side2 + side3 <= 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Round up only when complete laps are required.
        int targetKm = 5;
        int metersPerKm = 1000;
        double perimeter = side1 + side2 + side3;
        double rounds = targetKm * metersPerKm / perimeter;
        long fullRounds = (long)Math.ceil(rounds);

        System.out.println(
                "Rounds for 5 km: " +
                rounds +
                ". Whole rounds to cover at least 5 km: " +
                fullRounds);
    }
}
