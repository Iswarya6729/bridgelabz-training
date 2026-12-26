package com.capgemini.training.methods.level2;

/**
 * Generate five four-digit numbers and calculate statistics.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class RandomArrayStatistics {
    public int[] generate4DigitRandomArray(int size) {
        final int MIN_VALUE = 1000, RANGE = 9000;
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be positive.");
        }
        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = MIN_VALUE + (int) (Math.random() * RANGE);
        }
        return numbers;
    }

    public double[] findAverageMinMax(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array must not be empty.");
        }
        long sum = 0;
        int minimum = numbers[0], maximum = numbers[0];
        for (int number : numbers) {
            sum += number;
            minimum = Math.min(minimum, number);
            maximum = Math.max(maximum, number);
        }
        double average = (double) sum / numbers.length;
        return new double[]{average, minimum, maximum};
    }

    public static void main(String[] args) {
        final int COUNT = 5;
        RandomArrayStatistics calculator = new RandomArrayStatistics();
        int[] numbers = calculator.generate4DigitRandomArray(COUNT);
        double[] statistics = calculator.findAverageMinMax(numbers);
        System.out.println("Numbers: " + java.util.Arrays.toString(numbers));
        System.out.println("Average: " + statistics[0]);
        System.out.println("Minimum: " + statistics[1]);
        System.out.println("Maximum: " + statistics[2]);
    }
}
