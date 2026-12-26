package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the triangle area in square centimeters and square inches.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base cm: ");
        double baseCm = input.nextDouble();
        System.out.print("Enter height cm: ");
        double heightCm = input.nextDouble();
        input.close();

        // Area needs two factors of centimeters per inch.
        double half = 0.5;
        double cmPerInch = 2.54;
        double squareCm = half * baseCm * heightCm;
        double squareInches = squareCm / (cmPerInch * cmPerInch);

        System.out.println(
                "Triangle area: " +
                squareInches +
                " square inches and " +
                squareCm +
                " square centimeters");
    }
}
