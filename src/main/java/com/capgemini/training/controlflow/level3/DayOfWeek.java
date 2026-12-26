package com.capgemini.training.controlflow.level3;

/**
 * Calculate weekday using the Gregorian calendar formula.
 * Control Flow - Level 3, Practice 11.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class DayOfWeek {
    public static void main(String[] args) {
        // Read the month, day and year from command-line arguments.
        if (args.length != 3) {
            System.out.println("Usage: DayOfWeek <month> <day> <year>");
            return;
        }
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate the month and year before computing the date.
        if (month < 1 || month > 12 || year < 1582 || day < 1) {
            System.out.println("Invalid Gregorian date.");
            return;
        }
        boolean isLeapYear = (year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0;
        int daysInMonth = 31;
        if (month == 2) {
            daysInMonth = isLeapYear ? 29 : 28;
        } else if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        }
        if (day > daysInMonth) {
            System.out.println("Invalid Gregorian date.");
            return;
        }

        // Apply the four supplied formulas using integer division.
        long y0 = (long) year - (14 - month) / 12;
        long x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        long d0 = (day + x + 31 * m0 / 12) % 7;

        // Print the weekday code: Sunday = 0, Saturday = 6.
        System.out.println(d0);
    }
}
