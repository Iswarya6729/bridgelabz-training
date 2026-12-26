package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Determine whether a Gregorian year is a leap year.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class LeapYear {
    public static boolean isLeapYear(int year) {
        final int FIRST_GREGORIAN_YEAR = 1582;
        if (year < FIRST_GREGORIAN_YEAR) {
            throw new IllegalArgumentException("Year must be at least 1582.");
        }
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter year: ");
            int year = input.nextInt();
            boolean leap = isLeapYear(year);
            System.out.println(year + (leap ? " is a Leap Year" : " is not a Leap Year"));
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
