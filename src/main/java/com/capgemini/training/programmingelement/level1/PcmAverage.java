package com.capgemini.training.programmingelement.level1;

/**
 * Calculates the average of Physics, Chemistry and Mathematics marks.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class PcmAverage {
    public static void main(String[] args) {
        // Calculate the result for pcm average.
        String name = "Sam";
        int maths = 94;
        int physics = 95;
        int chemistry = 96;
        int subjectCount = 3;
        double average = (double)(maths + physics + chemistry) /
                subjectCount;

        System.out.println(
                name +
                "'s average mark in PCM is " +
                average +
                "%");
    }
}
