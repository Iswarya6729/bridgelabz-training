package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the discount amount and final fee from user input.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class StudentDiscount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter fee: ");
        double fee = input.nextDouble();
        System.out.print("Enter discount percent: ");
        double discountPercent = input.nextDouble();
        input.close();

        // Calculate the result for student discount.
        double percentScale = 100;
        double discount = fee * discountPercent / percentScale;
        double finalFee = fee - discount;

        System.out.println(
                "The discount amount is INR " +
                discount +
                " and final discounted fee is INR " +
                finalFee);
    }
}
