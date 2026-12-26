package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluates double expressions using arithmetic operator precedence.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = input.nextDouble();
        System.out.print("Enter b: ");
        double b = input.nextDouble();
        System.out.print("Enter c: ");
        double c = input.nextDouble();
        input.close();

        if (b == 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Double division preserves the fractional part.
        double first = a + b * c;
        double second = a * b + c;
        double third = c + a / b;
        double fourth = a % b + c;

        System.out.println(
                "The results of double operations are " +
                first +
                ", " +
                second +
                ", " +
                third +
                " and " +
                fourth);
    }
}
