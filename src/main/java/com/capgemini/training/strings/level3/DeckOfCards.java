package com.capgemini.training.strings.level3;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Initialize, shuffle and distribute a deck of cards.
 * String Lab - Level 3, Practice 10.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class DeckOfCards {
    public static String[] initializeDeck() {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                "Jack", "Queen", "King", "Ace"};
        int numberOfCards = suits.length * ranks.length;
        String[] deck = new String[numberOfCards];
        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
        return deck;
    }

    // Fisher-Yates shuffle: select a random card from the remaining cards.
    public static String[] shuffleDeck(String[] deck) {
        String[] shuffled = deck.clone();
        int cardCount = shuffled.length;
        for (int i = 0; i < cardCount; i++) {
            int randomIndex = i + (int) (Math.random() * (cardCount - i));
            String temporary = shuffled[i];
            shuffled[i] = shuffled[randomIndex];
            shuffled[randomIndex] = temporary;
        }
        return shuffled;
    }

    public static String[][] distributeCards(String[] deck, int cardCount, int playerCount) {
        if (cardCount < 1 || cardCount > deck.length || playerCount < 1
                || cardCount % playerCount != 0) {
            throw new IllegalArgumentException(
                    "Cards must be available and divisible among players.");
        }
        int cardsPerPlayer = cardCount / playerCount;
        String[][] players = new String[playerCount][cardsPerPlayer];
        int index = 0;
        for (int card = 0; card < cardsPerPlayer; card++) {
            for (int player = 0; player < playerCount; player++) {
                players[player][card] = deck[index++];
            }
        }
        return players;
    }

    public static void displayPlayers(String[][] players) {
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + ": "
                    + java.util.Arrays.toString(players[i]));
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter total cards to deal and number of players: ");
        int cardCount = input.nextInt();
        int playerCount = input.nextInt();
        String[] deck = initializeDeck();
        String[] shuffled = shuffleDeck(deck);
        String[][] players = distributeCards(shuffled, cardCount, playerCount);
        displayPlayers(players);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
