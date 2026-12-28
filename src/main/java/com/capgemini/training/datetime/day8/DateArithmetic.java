package com.capgemini.training.datetime.day8;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DateArithmetic {
    public static LocalDate calculateDate(LocalDate date) {
        int days = 7;
        int months = 1;
        int years = 2;
        int weeks = 3;
        // Apply the four operations sequentially.
        return date.plusDays(days).plusMonths(months)
                .plusYears(years).minusWeeks(weeks);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter date (yyyy-MM-dd): ");
            LocalDate date = LocalDate.parse(input.nextLine());
            LocalDate result = calculateDate(date);
            System.out.println("Original date: " + date);
            System.out.println("Final date: " + result);
        } catch (DateTimeException | NoSuchElementException e) {
            System.err.println("Invalid date: " + e.getMessage());
        }
    }
}
