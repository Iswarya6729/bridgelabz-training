package com.capgemini.training.datetime.day8;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DateComparison {
    public static String compareDates(LocalDate first, LocalDate second) {
        if (first.isBefore(second)) {
            return "First date is before the second date.";
        } else if (first.isAfter(second)) {
            return "First date is after the second date.";
        } else if (first.isEqual(second)) {
            return "Both dates are equal.";
        }
        throw new IllegalStateException("Unexpected comparison result.");
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first date (yyyy-MM-dd): ");
            LocalDate first = LocalDate.parse(input.nextLine());
            System.out.print("Enter second date (yyyy-MM-dd): ");
            LocalDate second = LocalDate.parse(input.nextLine());
            String result = compareDates(first, second);
            System.out.println(result);
        } catch (DateTimeException | NoSuchElementException e) {
            System.err.println("Invalid date: " + e.getMessage());
        }
    }
}
