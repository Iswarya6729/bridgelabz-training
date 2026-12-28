package com.capgemini.training.datetime.day8;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DateFormatting {
    public static String[] formatDate(LocalDate date) {
        // Use English to keep day and month names consistent.
        DateTimeFormatter first = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter second = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter third = DateTimeFormatter.ofPattern(
                "EEE, MMM dd, yyyy", Locale.ENGLISH);
        return new String[]{
            date.format(first), date.format(second), date.format(third)
        };
    }

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        String[] formattedDates = formatDate(today);
        for (String formatted : formattedDates) {
            System.out.println(formatted);
        }
    }
}
