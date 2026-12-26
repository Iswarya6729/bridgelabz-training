package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates a square side length from its perimeter.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter: ");
        double perimeter = input.nextDouble();
        input.close();

        // Calculate the result for square side.
        int sides = 4;
        double side = perimeter / sides;

        System.out.println(
                "The length of the side is " +
                side +
                " for a perimeter of " +
                perimeter);
    }
}
