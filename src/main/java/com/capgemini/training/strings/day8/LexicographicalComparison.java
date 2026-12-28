package com.capgemini.training.strings.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class LexicographicalComparison {
    public static int compareStrings(String first, String second) {
        int commonLength = Math.min(first.length(), second.length());

        // Compare characters by their numeric values, one by one.
        for (int i = 0; i < commonLength; i++) {
            if (first.charAt(i) < second.charAt(i)) {
                return -1;
            }
            if (first.charAt(i) > second.charAt(i)) {
                return 1;
            }
        }

        // If the common prefix matches, the shorter string comes first.
        if (first.length() < second.length()) {
            return -1;
        }
        if (first.length() > second.length()) {
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter first string: ");
            String first = input.nextLine();
            System.out.print("Enter second string: ");
            String second = input.nextLine();
            int order = compareStrings(first, second);
            if (order < 0) {
                System.out.println("\"" + first + "\" comes before \""
                        + second + "\" in lexicographical order");
            } else if (order > 0) {
                System.out.println("\"" + first + "\" comes after \""
                        + second + "\" in lexicographical order");
            } else {
                System.out.println("Both strings are equal.");
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
