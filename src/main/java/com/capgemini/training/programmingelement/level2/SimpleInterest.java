package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates simple interest from principal, rate and time.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal: ");
        double principal = input.nextDouble();
        System.out.print("Enter rate: ");
        double rate = input.nextDouble();
        System.out.print("Enter time: ");
        double time = input.nextDouble();
        input.close();

        // Calculate the result for simple interest.
        double percentScale = 100;
        double interest = principal * rate * time / percentScale;

        System.out.println(
                "The simple interest is " +
                interest +
                " for principal " +
                principal +
                ", rate " +
                rate +
                "% and time " +
                time +
                " years");
    }
}
