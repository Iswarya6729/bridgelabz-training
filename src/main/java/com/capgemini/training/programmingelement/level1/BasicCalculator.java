package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Performs addition, subtraction, multiplication and division.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number1: ");
        double number1 = input.nextDouble();
        System.out.print("Enter number2: ");
        double number2 = input.nextDouble();
        input.close();

        if (number2 == 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Calculate the result for basic calculator.
        double sum = number1 + number2;
        double difference = number1 - number2;
        double product = number1 * number2;
        double quotient = number1 / number2;

        System.out.println(
                "Addition, subtraction, multiplication and division of " +
                number1 +
                " and " +
                number2 +
                " give " +
                sum +
                ", " +
                difference +
                ", " +
                product +
                " and " +
                quotient);
    }
}
