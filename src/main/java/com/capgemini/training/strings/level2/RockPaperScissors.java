package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Play games and calculate win statistics.
 * String Lab - Level 2, Practice 9.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class RockPaperScissors {
    private static final String[] CHOICES = {"rock", "paper", "scissors"};

    public static String computerChoice() {
        int index = (int) (Math.random() * CHOICES.length);
        return CHOICES[index];
    }

    public static String validateChoice(String choice) {
        String normalized = choice.toLowerCase(java.util.Locale.ROOT);
        for (String allowed : CHOICES) {
            if (allowed.equals(normalized)) {
                return normalized;
            }
        }
        throw new IllegalArgumentException("Choose rock, paper or scissors.");
    }

    public static String findWinner(String player, String computer) {
        player = validateChoice(player);
        computer = validateChoice(computer);
        if (player.equals(computer)) {
            return "Tie";
        }
        boolean playerWins = (player.equals("rock") && computer.equals("scissors"))
                || (player.equals("paper") && computer.equals("rock"))
                || (player.equals("scissors") && computer.equals("paper"));
        return playerWins ? "Player" : "Computer";
    }

    public static String[][] calculateStatistics(String[][] games) {
        if (games.length == 0) {
            throw new IllegalArgumentException("Play at least one game.");
        }
        final String[] outcomes = {"Player", "Computer", "Tie"};
        final double PERCENT = 100.0;
        String[][] stats = new String[outcomes.length][4];
        for (int i = 0; i < outcomes.length; i++) {
            int count = 0;
            for (String[] game : games) {
                if (game[2].equals(outcomes[i])) {
                    count++;
                }
            }
            double average = (double) count / games.length;
            stats[i][0] = outcomes[i];
            stats[i][1] = String.valueOf(count);
            stats[i][2] = String.format(java.util.Locale.ROOT, "%.2f", average);
            stats[i][3] = String.format(java.util.Locale.ROOT, "%.2f%%", average * PERCENT);
        }
        return stats;
    }

    public static void displayResults(String[][] games, String[][] stats) {
        System.out.printf("%-12s %-12s %s%n", "Player", "Computer", "Winner");
        for (String[] game : games) {
            System.out.printf("%-12s %-12s %s%n", game[0], game[1], game[2]);
        }
        System.out.printf("%-12s %-8s %-10s %s%n", "Outcome", "Count", "Average", "Percent");
        for (String[] row : stats) {
            System.out.printf("%-12s %-8s %-10s %s%n", row[0], row[1], row[2], row[3]);
        }
    }

    private static void run(Scanner input) {
        final int MAX_GAMES = 1000, COLUMNS = 3;
        System.out.print("Enter number of games: ");
        int count = input.nextInt();
        if (count < 1 || count > MAX_GAMES) {
            throw new IllegalArgumentException("Enter 1 to " + MAX_GAMES + " games.");
        }
        String[][] games = new String[count][COLUMNS];
        for (int i = 0; i < games.length; i++) {
            System.out.print("Choose rock, paper or scissors: ");
            games[i][0] = validateChoice(input.next());
            games[i][1] = computerChoice();
            games[i][2] = findWinner(games[i][0], games[i][1]);
        }
        displayResults(games, calculateStatistics(games));
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
