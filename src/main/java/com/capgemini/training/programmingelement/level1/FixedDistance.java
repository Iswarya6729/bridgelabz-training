package com.capgemini.training.programmingelement.level1;

/**
 * Converts a given fixed distance from kilometers to miles.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class FixedDistance {
    public static void main(String[] args) {
        // Calculate the result for fixed distance.
        double kilometers = 10.8;
        double kmPerMile = 1.6;
        double miles = kilometers / kmPerMile;

        System.out.println(
                "The distance " +
                kilometers +
                " km in miles is " +
                miles);
    }
}
