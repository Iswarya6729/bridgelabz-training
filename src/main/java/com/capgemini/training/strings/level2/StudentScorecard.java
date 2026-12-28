package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Calculate PCM scores, percentages and grades.
 * String Lab - Level 2, Practice 10.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class StudentScorecard {
    private static final int SUBJECT_COUNT = 3, MAX_MARKS = 100;

    public static int[][] generateScores(int count) {
        final int MIN_SCORE = 10, SCORE_OPTIONS = 90;
        validateCount(count);
        int[][] scores = new int[count][SUBJECT_COUNT];
        for (int[] row : scores) {
            for (int i = 0; i < row.length; i++) {
                row[i] = MIN_SCORE + (int) (Math.random() * SCORE_OPTIONS);
            }
        }
        return scores;
    }

    public static void validateCount(int count) {
        final int MAX_STUDENTS = 10000;
        if (count < 1 || count > MAX_STUDENTS) {
            throw new IllegalArgumentException("Invalid student count.");
        }
    }

    public static double roundTwoDigits(double value) {
        final double SCALE = 100.0;
        return Math.round(value * SCALE) / SCALE;
    }

    public static double[][] calculateResults(int[][] scores) {
        double[][] results = new double[scores.length][3];
        for (int i = 0; i < scores.length; i++) {
            int total = 0;
            if (scores[i].length != SUBJECT_COUNT) {
                throw new IllegalArgumentException("Three subjects are required.");
            }
            for (int score : scores[i]) {
                if (score < 0 || score > MAX_MARKS) {
                    throw new IllegalArgumentException("Marks must be from 0 to 100.");
                }
                total += score;
            }
            results[i][0] = total;
            results[i][1] = roundTwoDigits((double) total / SUBJECT_COUNT);
            results[i][2] = roundTwoDigits(total * 100.0 / (SUBJECT_COUNT * MAX_MARKS));
        }
        return results;
    }

    public static String findGrade(double percentage) {
        final int GRADE_A = 80, GRADE_B = 70, GRADE_C = 60, GRADE_D = 50, GRADE_E = 40;
        if (percentage >= GRADE_A) {
            return "A";
        }
        if (percentage >= GRADE_B) {
            return "B";
        }
        if (percentage >= GRADE_C) {
            return "C";
        }
        if (percentage >= GRADE_D) {
            return "D";
        }
        if (percentage >= GRADE_E) {
            return "E";
        }
        return "R";
    }

    public static String[][] calculateGrades(double[][] results) {
        String[][] grades = new String[results.length][2];
        for (int i = 0; i < grades.length; i++) {
            grades[i][0] = String.valueOf(i + 1);
            grades[i][1] = findGrade(results[i][2]);
        }
        return grades;
    }

    public static void displayScorecard(int[][] scores, double[][] results, String[][] grades) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal"
                + "\tAverage\tPercent\tGrade");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf(java.util.Locale.ROOT,
                    "%s\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f%%\t%s%n",
                    grades[i][0], scores[i][0], scores[i][1], scores[i][2],
                    results[i][0], results[i][1], results[i][2], grades[i][1]);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter number of students: ");
        int count = input.nextInt();
        validateCount(count);
        System.out.print("Random scores (R) or manual scores (M)? ");
        String mode = input.next();
        int[][] scores;
        if (mode.equalsIgnoreCase("R")) {
            scores = generateScores(count);
        } else if (mode.equalsIgnoreCase("M")) {
            scores = new int[count][SUBJECT_COUNT];
            for (int i = 0; i < scores.length; i++) {
                System.out.print("Enter Physics, Chemistry and Maths marks: ");
                for (int j = 0; j < scores[i].length; j++) {
                    scores[i][j] = input.nextInt();
                }
            }
        } else {
            throw new IllegalArgumentException("Choose R or M.");
        }
        double[][] results = calculateResults(scores);
        displayScorecard(scores, results, calculateGrades(results));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
