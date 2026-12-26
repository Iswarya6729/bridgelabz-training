package com.capgemini.training.programmingelement.level1;

/**
 * Calculates Harry's age using his birth year and the given year.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class HarryAge {
    public static void main(String[] args) {
        // Calculate the result for harry age.
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;
        int age = currentYear - birthYear;

        System.out.println(
                name +
                "'s age in " +
                currentYear +
                " is " +
                age);
    }
}
