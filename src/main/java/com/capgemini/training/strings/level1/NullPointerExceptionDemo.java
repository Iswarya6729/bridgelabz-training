package com.capgemini.training.strings.level1;



/**
 * Generate and handle NullPointerException.
 * String Lab - Level 1, Practice 4.
 * @author Iswarya S
 * @since 29-12-2026
 */
public class NullPointerExceptionDemo {
    public static void generateException() {
        String text = null;
        System.out.println(text.length());
    }

    public static void handleException() {
        try {
            generateException();
        } catch (NullPointerException exception) {
            System.out.println("Handled NullPointerException: null has no length.");
        }
    }

    public static void main(String[] args) {
        try {
            generateException();
        } catch (NullPointerException exception) {
            System.out.println("Generated: " + exception.getClass().getSimpleName());
        }
        handleException();
    }
}
