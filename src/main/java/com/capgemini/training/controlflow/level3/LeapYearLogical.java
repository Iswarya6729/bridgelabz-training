package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Determine leap year with a combined Boolean expression.
 * Control Flow - Level 3, Practice 2.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class LeapYearLogical {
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
        // Combine the divisibility rules in one leap-year condition.
        boolean isLeapYear = (year % FOUR == 0 && year % CENTURY != 0)
                || year % FOUR_CENTURIES == 0;

        // Validate the year, then display the result.
        if (year < FIRST_YEAR) {
            System.out.println("Enter a Gregorian year from 1582 onward.");
        } else if (isLeapYear) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }
    }
}
