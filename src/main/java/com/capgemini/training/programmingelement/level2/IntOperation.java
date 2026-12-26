package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Evaluates integer expressions using arithmetic operator precedence.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = input.nextInt();
        System.out.print("Enter b: ");
        int b = input.nextInt();
        System.out.print("Enter c: ");
        int c = input.nextInt();
        input.close();

        if (b == 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Multiplication, division and remainder precede addition.
        int first = a + b * c;
        int second = a * b + c;
        int third = c + a / b;
        int fourth = a % b + c;

        System.out.println(
                "The results of integer operations are " +
                first +
                ", " +
                second +
                ", " +
                third +
                " and " +
                fourth);
    }
}
