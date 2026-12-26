package com.capgemini.training.methods.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Display a Gregorian monthly calendar.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class MonthlyCalendar {
    public static String getMonthName(int month) {
        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        if (month < 1 || month > months.length) {
            throw new IllegalArgumentException("Month must be 1 through 12.");
        }
        return months[month - 1];
    }

    public static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static int getDaysInMonth(int month, int year) {
        getMonthName(month); // Validate the month before indexing.
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && isLeapYear(year)) {
            return 29;
        }
        return days[month - 1];
    }

    public static int getFirstDayOfMonth(int month, int year) {
        getMonthName(month);
        final int MIN_YEAR = 1582, MAX_YEAR = 9999, DAYS_IN_WEEK = 7;
        if (year < MIN_YEAR || year > MAX_YEAR) {
            throw new IllegalArgumentException("Year must be 1582 through 9999.");
        }
        int adjustedYear = year - (14 - month) / 12;
        int x = adjustedYear + adjustedYear / 4 - adjustedYear / 100
                + adjustedYear / 400;
        int adjustedMonth = month + 12 * ((14 - month) / 12) - 2;
        int firstDay = (1 + x + 31 * adjustedMonth / 12) % DAYS_IN_WEEK;
        return firstDay;
    }

    public static void displayCalendar(int month, int year) {
        final int DAYS_IN_WEEK = 7;
        int firstDay = getFirstDayOfMonth(month, year);
        int days = getDaysInMonth(month, year);
        System.out.println(getMonthName(month) + " " + year);
        System.out.println(" Su Mo Tu We Th Fr Sa");
        for (int i = 0; i < firstDay; i++) {
            System.out.print("   ");
        }
        for (int day = 1; day <= days; day++) {
            System.out.printf("%3d", day);
            if ((firstDay + day) % DAYS_IN_WEEK == 0) {
                System.out.println();
            }
        }
        if ((firstDay + days) % DAYS_IN_WEEK != 0) {
            System.out.println();
        }
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter month and year: ");
            int month = input.nextInt();
            int year = input.nextInt();
            displayCalendar(month, year);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
