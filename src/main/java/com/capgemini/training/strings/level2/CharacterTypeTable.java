package com.capgemini.training.strings.level2;

import java.util.Scanner;
import java.util.NoSuchElementException;

/**
 * Display each character and its type.
 * String Lab - Level 2, Practice 6.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class CharacterTypeTable {
    public static String classifyCharacter(char character) {
        final int CASE_DIFFERENCE = 'a' - 'A';
        if (character >= 'A' && character <= 'Z') {
            character = (char) (character + CASE_DIFFERENCE);
        }
        if (character < 'a' || character > 'z') {
            return "Not a Letter";
        }
        if (character == 'a' || character == 'e' || character == 'i'
                || character == 'o' || character == 'u') {
            return "Vowel";
        }
        return "Consonant";
    }

    public static String[][] createCharacterTable(String text) {
        final int COLUMNS = 2;
        String[][] table = new String[text.length()][COLUMNS];
        for (int i = 0; i < table.length; i++) {
            char character = text.charAt(i);
            table[i][0] = String.valueOf(character);
            table[i][1] = classifyCharacter(character);
        }
        return table;
    }

    public static void displayTable(String[][] table) {
        System.out.printf("%-12s %s%n", "Character", "Type");
        for (String[] row : table) {
            String label = row[0].equals(" ") ? "[space]" : row[0];
            System.out.printf("%-12s %s%n", label, row[1]);
        }
    }

    private static void run(Scanner input) {
        System.out.print("Enter text: ");
        String text = input.nextLine();
        String[][] table = createCharacterTable(text);
        displayTable(table);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            run(input);
        } catch (IllegalArgumentException | NoSuchElementException exception) {
            System.err.println("Invalid input: " + exception.getMessage());
        }
    }
}
