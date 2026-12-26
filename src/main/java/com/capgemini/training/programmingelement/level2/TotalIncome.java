package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates total income from salary and bonus.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter bonus: ");
        double bonus = input.nextDouble();
        input.close();

        // Calculate the result for total income.
        double income = salary + bonus;

        System.out.println(
                "The salary is INR " +
                salary +
                " and bonus is INR " +
                bonus +
                ". Hence total income is INR " +
                income);
    }
}
