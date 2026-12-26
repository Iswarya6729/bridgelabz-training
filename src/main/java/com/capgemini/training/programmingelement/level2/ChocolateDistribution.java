package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Computes the equal share and remainder of chocolates among children.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();
        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();
        input.close();

        if (numberOfChildren <= 0) {
            System.out.println("Invalid divisor. Check your input.");
            return;
        }

        // Calculate the result for chocolate distribution.
        int each = numberOfChocolates / numberOfChildren;
        int remaining = numberOfChocolates % numberOfChildren;

        System.out.println(
                "Each child gets " +
                each +
                " chocolates and the number remaining is " +
                remaining);
    }
}
