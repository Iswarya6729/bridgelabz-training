package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class MaximumOfThree {
    public static int[] readNumbers(Scanner input) {
        System.out.print("Enter three integers: ");
        int first = input.nextInt();
        int second = input.nextInt();
        int third = input.nextInt();
        return new int[]{first, second, third};
    }

    public static int findMaximum(int first, int second, int third) {
        int maximum = first;
        if (second > maximum) {
            maximum = second;
        }
        if (third > maximum) {
            maximum = third;
        }
        return maximum;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] numbers = readNumbers(input);
            int maximum = findMaximum(numbers[0], numbers[1], numbers[2]);
            System.out.println("Maximum: " + maximum);
        } catch (NoSuchElementException exception) {
            System.err.println("Invalid input: enter three integers.");
        }
    }
}
