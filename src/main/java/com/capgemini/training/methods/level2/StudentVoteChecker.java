package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Check voting eligibility for ten students.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class StudentVoteChecker {
    public boolean canStudentVote(int age) {
        final int VOTING_AGE = 18;
        if (age < 0) {
            return false;
        }
        return age >= VOTING_AGE;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            final int STUDENT_COUNT = 10;
            int[] ages = new int[STUDENT_COUNT];
            StudentVoteChecker checker = new StudentVoteChecker();
            System.out.println("Enter ages of ten students:");
            for (int i = 0; i < ages.length; i++) {
                ages[i] = input.nextInt();
            }
            for (int age : ages) {
                boolean canVote = checker.canStudentVote(age);
                System.out.println("Age " + age + ": " + (canVote
                        ? "Can vote" : "Cannot vote"));
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
