package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.Random;
import java.util.Locale;

public class NumberGuessingGame {
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;

    // Randomly choose a number in the remaining inclusive range.
    public static int generateGuess(int low, int high, Random random) {
        if (low > high) {
            throw new IllegalArgumentException("No possible guesses remain.");
        }
        return low + random.nextInt(high - low + 1);
    }

    public static String receiveFeedback(Scanner input) {
        while (true) {
            System.out.print("Too high, too low or correct (H/L/C): ");
            String answer = input.next().toUpperCase(Locale.ROOT);
            if (answer.equals("H") || answer.equals("L")
                    || answer.equals("C")) {
                return answer;
            }
            System.out.println("Please enter H, L or C.");
        }
    }

    // Return the updated range after incorrect feedback.
    public static int[] updateRange(int low, int high, int guess,
                                    String feedback) {
        if (feedback.equals("H")) {
            high = guess - 1;
        } else if (feedback.equals("L")) {
            low = guess + 1;
        } else {
            throw new IllegalArgumentException("Expected H or L.");
        }
        return new int[]{low, high};
    }

    public static void play(Scanner input, Random random) {
        int low = MIN_NUMBER;
        int high = MAX_NUMBER;
        int attempts = 0;
        System.out.println("Think of a number between 1 and 100.");
        while (low <= high) {
            int guess = generateGuess(low, high, random);
            attempts++;
            System.out.println("My guess: " + guess);
            String feedback = receiveFeedback(input);
            if (feedback.equals("C")) {
                System.out.println("Guessed in " + attempts + " attempt(s).");
                return;
            }
            int[] range = updateRange(low, high, guess, feedback);
            low = range[0];
            high = range[1];
        }
        System.out.println("Inconsistent feedback: no possible number.");
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            play(input, new Random());
        } catch (NoSuchElementException exception) {
            System.err.println("Invalid input: feedback missing.");
        }
    }
}
