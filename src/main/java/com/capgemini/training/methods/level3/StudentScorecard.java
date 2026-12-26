package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Generate PCM marks and display student scorecards.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class StudentScorecard {
    public static int[][] generatePcmScores(int count) {
        final int SUBJECT_COUNT = 3, LOW = 10, HIGH = 99, MAX_STUDENTS = 10000;
        if (count <= 0 || count > MAX_STUDENTS) {
            throw new IllegalArgumentException("Student count must be 1 to " + MAX_STUDENTS);
        }
        int[][] scores = new int[count][SUBJECT_COUNT];
        for (int[] student : scores) {
            for (int i = 0; i < student.length; i++) {
                student[i] = LOW + (int) (Math.random() * (HIGH - LOW + 1));
            }
        }
        return scores;
    }

    public static double roundTwoDigits(double value) {
        final double SCALE = 100.0;
        return Math.round(value * SCALE) / SCALE;
    }

    public static double[][] calculateResults(int[][] scores) {
        final int RESULT_COLUMNS = 3, MAX_MARKS = 100;
        double[][] results = new double[scores.length][RESULT_COLUMNS];
        for (int i = 0; i < scores.length; i++) {
            int total = 0;
            for (int score : scores[i]) {
                total += score;
            }
            double average = (double) total / scores[i].length;
            double percentage = total * 100.0 / (scores[i].length * MAX_MARKS);
            results[i][0] = total;
            results[i][1] = roundTwoDigits(average);
            results[i][2] = roundTwoDigits(percentage);
        }
        return results;
    }

    public static String findGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }

    public static void displayScorecard(int[][] scores, double[][] results) {
        System.out.println(
                "Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade");
        for (int i = 0; i < scores.length; i++) {
            System.out.printf(java.util.Locale.US, "%d\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f%%\t%s%n",
                    i + 1, scores[i][0], scores[i][1], scores[i][2], results[i][0],
                    results[i][1], results[i][2], findGrade(results[i][2]));
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter number of students: ");
            int count = input.nextInt();
            int[][] scores = generatePcmScores(count);
            double[][] results = calculateResults(scores);
            displayScorecard(scores, results);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
