package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Classify five integers and compare first and last.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberClassification {
    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    public static int compare(int number1, int number2) {
        return Integer.compare(number1, number2);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            final int COUNT = 5;
            int[] numbers = new int[COUNT];
            System.out.println("Enter five integers:");
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = input.nextInt();
            }
            for (int number : numbers) {
                if (isPositive(number)) {
                    System.out.println(number + " is positive and " + (isEven(number)
                            ? "even" : "odd"));
                } else {
                    System.out.println(number + (number == 0 ? " is zero" : " is negative"));
                }
            }
            int comparison = compare(numbers[0], numbers[numbers.length - 1]);
            String relation = comparison == 0 ? "equal to" : comparison > 0
                    ? "greater than" : "less than";
            System.out.println("First is " + relation + " last");
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
