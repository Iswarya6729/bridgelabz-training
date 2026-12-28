package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Display a Gregorian monthly calendar.
 * String Lab - Level 3, Practice 9.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class MonthlyCalendar {
    private static final String[] MONTHS = {"January", "February", "March", "April",
            "May", "June", "July", "August", "September", "October", "November", "December"};
    private static final int[] DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    public static void validateDate(int month, int year) {
        if (month < 1 || month > MONTHS.length || year < 1582 || year > 9999) {
            throw new IllegalArgumentException("Enter month 1-12 and year 1582-9999.");
        }
    }

    public static String getMonthName(int month) {
        if (month < 1 || month > MONTHS.length) {
            throw new IllegalArgumentException("Invalid month.");
        }
        return MONTHS[month - 1];
    }

    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static int getDaysInMonth(int month, int year) {
        validateDate(month, year);
        final int FEBRUARY = 2;
        return (month == FEBRUARY && isLeapYear(year)) ? 29 : DAYS[month - 1];
    }

    public static int findFirstDay(int month, int year) {
        validateDate(month, year);
        final int FIRST_DAY = 1, DAYS_PER_WEEK = 7;
        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;
        return (FIRST_DAY + x + 31 * m0 / 12) % DAYS_PER_WEEK;
    }

    public static void displayCalendar(int month, int year) {
        int firstDay = findFirstDay(month, year);
        int days = getDaysInMonth(month, year);
        final int DAYS_PER_WEEK = 7;
        System.out.println(getMonthName(month) + " " + year);
        System.out.println(" Su Mo Tu We Th Fr Sa");
        for (int i = 0; i < firstDay; i++) {
            System.out.print("   ");
        }
        for (int day = 1; day <= days; day++) {
            System.out.printf("%3d", day);
            if ((firstDay + day) % DAYS_PER_WEEK == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }

    private static void run(Scanner input) {
        System.out.print("Enter month and year: ");
        int month = input.nextInt();
        int year = input.nextInt();
        displayCalendar(month, year);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
