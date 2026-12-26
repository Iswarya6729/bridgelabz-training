package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Converts a height in centimeters to feet and remaining inches.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter height cm: ");
        double heightCm = input.nextDouble();
        input.close();

        // Keep only the leftover inches after counting whole feet.
        double cmPerInch = 2.54;
        int inchesPerFoot = 12;
        double totalInches = heightCm / cmPerInch;
        int feet = (int)(totalInches / inchesPerFoot);
        double inches = totalInches - feet * inchesPerFoot;

        System.out.println(
                "Your height is " +
                heightCm +
                " cm, or " +
                feet +
                " feet and " +
                inches +
                " inches");
    }
}
