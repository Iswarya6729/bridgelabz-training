package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Display student voting eligibility.
 * String Lab - Level 2, Practice 8.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class StudentVotingTable {
    public static int[] generateAges(int count) {
        final int MIN_AGE = 10, AGE_OPTIONS = 90;
        if (count < 0 || count > 10000) {
            throw new IllegalArgumentException("Invalid student count.");
        }
        int[] ages = new int[count];
        for (int i = 0; i < ages.length; i++) {
            ages[i] = MIN_AGE + (int) (Math.random() * AGE_OPTIONS);
        }
        return ages;
    }

    public static String[][] createVotingTable(int[] ages) {
        final int VOTING_AGE = 18, COLUMNS = 2;
        String[][] table = new String[ages.length][COLUMNS];
        for (int i = 0; i < ages.length; i++) {
            boolean canVote = ages[i] >= 0 && ages[i] >= VOTING_AGE;
            table[i][0] = String.valueOf(ages[i]);
            table[i][1] = String.valueOf(canVote);
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-10s %s%n", "Age", "Can vote");
        for (String[] row : table) {
            System.out.printf("%-10s %s%n", row[0], row[1]);
        }
    }

    private static void run(Scanner input) {
        final int STUDENT_COUNT = 10;
        System.out.print("Generate random ages (R) or enter ages manually (M)? ");
        String mode = input.next();
        int[] ages;
        if (mode.equalsIgnoreCase("R")) {
            ages = generateAges(STUDENT_COUNT);
        } else if (mode.equalsIgnoreCase("M")) {
            ages = new int[STUDENT_COUNT];
            System.out.println("Enter ten student ages:");
            for (int i = 0; i < ages.length; i++) {
                ages[i] = input.nextInt();
            }
        } else {
            throw new IllegalArgumentException("Choose R or M.");
        }
        displayTable(createVotingTable(ages));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
