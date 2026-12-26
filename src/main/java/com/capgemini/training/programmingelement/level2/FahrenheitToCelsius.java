package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts Fahrenheit temperature to Celsius.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter fahrenheit: ");
        double fahrenheit = input.nextDouble();
        input.close();

        // Calculate the result for fahrenheit to celsius.
        double scale = 5.0 / 9.0;
        double offset = 32;
        double celsius = (fahrenheit - offset) * scale;

        System.out.println(
                fahrenheit +
                " Fahrenheit is " +
                celsius +
                " Celsius");
    }
}
