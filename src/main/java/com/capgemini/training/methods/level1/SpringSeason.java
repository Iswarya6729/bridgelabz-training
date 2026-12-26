package com.capgemini.training.methods.level1;

/**
 * Check whether a command-line date lies in spring.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class SpringSeason {
    public static boolean isSpringSeason(int month, int day) {
        int[] daysInMonth = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month < 1 || month > daysInMonth.length
                || day < 1 || day > daysInMonth[month - 1]) {
            throw new IllegalArgumentException("Invalid month or day.");
        }
        final int START_MONTH = 3, END_MONTH = 6, BOUNDARY_DAY = 20;
        return (month == START_MONTH && day >= BOUNDARY_DAY)
                || (month > START_MONTH && month < END_MONTH)
                || (month == END_MONTH && day <= BOUNDARY_DAY);
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                throw new IllegalArgumentException(
                        "Enter month and day as command-line arguments.");
            }
            int month = Integer.parseInt(args[0]);
            int day = Integer.parseInt(args[1]);
            boolean spring = isSpringSeason(month, day);
            System.out.println(spring ? "Its a Spring Season" : "Not a Spring Season");
        } catch (IllegalArgumentException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
