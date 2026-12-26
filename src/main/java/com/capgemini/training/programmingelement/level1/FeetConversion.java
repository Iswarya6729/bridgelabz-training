package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts a distance in feet to yards and miles.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class FeetConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();
        input.close();

        // Calculate the result for feet conversion.
        int feetPerYard = 3;
        int yardsPerMile = 1760;
        double yards = distanceInFeet / feetPerYard;
        double miles = yards / yardsPerMile;

        System.out.println(
                distanceInFeet +
                " feet equals " +
                yards +
                " yards or " +
                miles +
                " miles");
    }
}
