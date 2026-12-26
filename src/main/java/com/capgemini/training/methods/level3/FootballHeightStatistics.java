package com.capgemini.training.methods.level3;

/**
 * Generate player heights and calculate summary statistics.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class FootballHeightStatistics {
    public static int[] generateHeights(int count) {
        final int LOW = 150, HIGH = 250;
        if (count <= 0) {
            throw new IllegalArgumentException("Count must be positive.");
        }
        int[] heights = new int[count];
        for (int i = 0; i < heights.length; i++) {
            heights[i] = LOW + (int) (Math.random() * (HIGH - LOW + 1));
        }
        return heights;
    }

    public static int sumHeights(int[] heights) {
        int sum = 0;
        for (int height : heights) {
            sum += height;
        }
        return sum;
    }

    public static double findMeanHeight(int[] heights) {
        return (double) sumHeights(heights) / heights.length;
    }

    public static int findShortestHeight(int[] heights) {
        int shortest = heights[0];
        for (int height : heights) {
            shortest = Math.min(shortest, height);
        }
        return shortest;
    }

    public static int findTallestHeight(int[] heights) {
        int tallest = heights[0];
        for (int height : heights) {
            tallest = Math.max(tallest, height);
        }
        return tallest;
    }

    public static void main(String[] args) {
        final int PLAYER_COUNT = 11;
        int[] heights = generateHeights(PLAYER_COUNT);
        System.out.println("Heights: " + java.util.Arrays.toString(heights));
        System.out.println("Sum: " + sumHeights(heights));
        System.out.println("Mean height: " + findMeanHeight(heights));
        System.out.println("Shortest: " + findShortestHeight(heights));
        System.out.println("Tallest: " + findTallestHeight(heights));
    }
}
