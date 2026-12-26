package com.capgemini.training.programmingelement.level1;

/**
 * Calculates the profit and profit percentage from cost and selling prices.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class ProfitCalculation {
    public static void main(String[] args) {
        // Calculate the result for profit calculation.
        double costPrice = 129;
        double sellingPrice = 191;
        double percentScale = 100;
        double profit = sellingPrice - costPrice;
        double profitPercent = profit / costPrice * percentScale;

        System.out.println(
                "The Cost Price is INR " +
                costPrice +
                " and Selling Price is INR " +
                sellingPrice +
                "\nThe Profit is INR " +
                profit +
                " and the Profit Percentage is " +
                profitPercent +
                "%");
    }
}
