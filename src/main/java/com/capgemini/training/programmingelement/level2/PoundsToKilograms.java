package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts weight from pounds to kilograms.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter weight pounds: ");
        double weightPounds = input.nextDouble();
        input.close();

        // Calculate the result for pounds to kilograms.
        double poundsPerKg = 2.2;
        double weightKg = weightPounds / poundsPerKg;

        System.out.println(
                "Weight in pounds: " +
                weightPounds +
                " and in kg: " +
                weightKg);
    }
}
