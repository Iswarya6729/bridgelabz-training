package com.capgemini.training.controlflow.level1;

/**
 * Check whether a month and day are in spring.
 * Control Flow - Level 1, Practice 7.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class SpringSeason {
    public static void main(String[] args) {
        // Read the month and day from command-line arguments.
        if (args.length != 2) {
            System.out.println("Usage: SpringSeason <month> <day>");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Test the March 20 to June 20 range, including both endpoints.
        final int START_DAY = 20;
        final int END_DAY = 20;
        boolean isSpring = (month == 3 && day >= START_DAY && day <= 31)
                || (month == 4 && day >= 1 && day <= 30)
                || (month == 5 && day >= 1 && day <= 31)
                || (month == 6 && day >= 1 && day <= END_DAY);

        // Display the season.
        if (isSpring) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
