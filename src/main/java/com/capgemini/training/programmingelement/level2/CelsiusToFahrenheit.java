package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Converts Celsius temperature to Fahrenheit.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter celsius: ");
        double celsius = input.nextDouble();
        input.close();

        // Calculate the result for celsius to fahrenheit.
        double scale = 9.0 / 5.0;
        double offset = 32;
        double fahrenheit = celsius * scale + offset;

        System.out.println(
                celsius +
                " Celsius is " +
                fahrenheit +
                " Fahrenheit");
    }
}
