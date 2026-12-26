package com.capgemini.training.methods.level1;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Find the smallest and largest of three integers.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class SmallestLargest {
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = Math.min(number1, Math.min(number2, number3));
        int largest = Math.max(number1, Math.max(number2, number3));
        return new int[]{smallest, largest};
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            System.out.print("Enter three integers: ");
            int firstNumber = input.nextInt();
            int secondNumber = input.nextInt();
            int thirdNumber = input.nextInt();
            int[] result = findSmallestAndLargest(firstNumber, secondNumber, thirdNumber);
            System.out.println("Smallest: " + result[0]);
            System.out.println("Largest: " + result[1]);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
