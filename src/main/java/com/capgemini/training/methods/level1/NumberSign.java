package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Return a sign indicator for an integer.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class NumberSign {
    public static int checkNumberSign(int number) {
        if (number < 0) {
            return -1;
        } else if (number > 0) {
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter integer: ");
            int number = input.nextInt();
            int sign = checkNumberSign(number);
            String result = sign < 0 ? "Negative" : sign > 0 ? "Positive" : "Zero";
            System.out.println("Sign: " + sign + " (" + result + ")");
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
