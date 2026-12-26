package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the total purchase price from unit price and quantity.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter unit price: ");
        double unitPrice = input.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = input.nextInt();
        input.close();

        // Calculate the result for purchase price.
        double totalPrice = unitPrice * quantity;

        System.out.println(
                "The total purchase price is INR " +
                totalPrice +
                " for quantity " +
                quantity +
                " and unit price INR " +
                unitPrice);
    }
}
