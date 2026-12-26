package com.capgemini.training.programmingelement.level1;

/**
 * Calculates the course discount and final discounted fee.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class CourseDiscount {
    public static void main(String[] args) {
        // Calculate the result for course discount.
        double fee = 125000;
        double discountPercent = 10;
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
