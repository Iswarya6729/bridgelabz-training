package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Check voting eligibility based on age.
 * Control Flow - Level 1, Practice 5.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class VotingEligibility {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        input.close();

        // Determine whether the person meets the required age.
        final int MINIMUM_AGE = 18;
        boolean canVote = age >= MINIMUM_AGE;

        // Display the result using an if-else condition.
        if (canVote) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
    }
}
