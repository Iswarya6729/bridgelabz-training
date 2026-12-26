package com.capgemini.training.programmingelement.level1;

/**
 * Computes the equal share and remainder of pens among students.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class PenDistribution {
    public static void main(String[] args) {
        // Calculate the result for pen distribution.
        int pens = 14;
        int students = 3;
        int pensPerStudent = pens / students;
        int remaining = pens % students;

        System.out.println(
                "The pens per student: " +
                pensPerStudent +
                ". Remaining pens: " +
                remaining);
    }
}
