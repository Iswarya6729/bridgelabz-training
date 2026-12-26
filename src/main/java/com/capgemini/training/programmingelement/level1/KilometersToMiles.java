package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts a user-entered distance from kilometers to miles.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter km: ");
        double km = input.nextDouble();
        input.close();

        // Calculate the result for kilometers to miles.
        double kmPerMile = 1.6;
        double miles = km / kmPerMile;

        System.out.println(
                "The total miles is " +
                miles +
                " for the given " +
                km +
                " km");
    }
}
