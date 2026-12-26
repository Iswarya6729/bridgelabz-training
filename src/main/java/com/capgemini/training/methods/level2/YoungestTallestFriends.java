package com.capgemini.training.methods.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Identify the youngest and tallest friend.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class YoungestTallestFriends {
    public static int findYoungest(int[] ages) {
        int youngest = 0;
        for (int i = 1; i < ages.length; i++) {
            if (ages[i] < ages[youngest]) {
                youngest = i;
            }
        }
        return youngest;
    }

    public static int findTallest(double[] heights) {
        int tallest = 0;
        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > heights[tallest]) {
                tallest = i;
            }
        }
        return tallest;
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in).useLocale(java.util.Locale.US)) {
            String[] names = {"Amar", "Akbar", "Anthony"};
            int[] ages = new int[names.length];
            double[] heights = new double[names.length];
            for (int i = 0; i < names.length; i++) {
                System.out.print("Enter age and height in cm for " + names[i] + ": ");
                ages[i] = input.nextInt();
                heights[i] = input.nextDouble();
                if (ages[i] < 0 || !(heights[i] > 0) || !Double.isFinite(heights[i])) {
                    throw new IllegalArgumentException("Invalid age or height.");
                }
            }
            int youngest = findYoungest(ages);
            int tallest = findTallest(heights);
            // Report ties rather than arbitrarily dropping any friend.
            for (int i = 0; i < names.length; i++) {
                if (ages[i] == ages[youngest]) {
                    System.out.println("Youngest: " + names[i]);
                }
                if (heights[i] == heights[tallest]) {
                    System.out.println("Tallest: " + names[i]);
                }
            }
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
