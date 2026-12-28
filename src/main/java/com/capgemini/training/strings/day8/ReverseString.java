package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ReverseString {
    public static String reverseString(String text) {
        StringBuilder reversed = new StringBuilder();

        // Visit characters from the last index to the first.
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = input.nextLine();
            String result = reverseString(text);
            System.out.println("Reversed string: " + result);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
