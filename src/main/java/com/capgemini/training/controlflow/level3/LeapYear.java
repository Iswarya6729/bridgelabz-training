package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Determine leap year with multiple if-else conditions.
 * Control Flow - Level 3, Practice 1.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class LeapYear {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = input.nextInt();
        input.close();

        // The exercise is restricted to Gregorian-calendar years.
        final int FIRST_YEAR = 1582;
        final int FOUR = 4;
        final int CENTURY = 100;
        final int FOUR_CENTURIES = 400;
        if (year < FIRST_YEAR) {
            System.out.println("Enter a Gregorian year from 1582 onward.");
            return;
        }

        // Century years must be divisible by 400 to be leap years.
        boolean isLeapYear;
        if (year % FOUR_CENTURIES == 0) {
            isLeapYear = true;
        } else if (year % CENTURY == 0) {
            isLeapYear = false;
        } else if (year % FOUR == 0) {
            isLeapYear = true;
        } else {
            isLeapYear = false;
        }

        // Display the result.
        if (isLeapYear) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
    }
}
