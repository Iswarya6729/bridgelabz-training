package com.capgemini.training.controlflow.level2;

import java.util.Scanner;

/**
 * Find the youngest and tallest of three friends.
 * Control Flow - Level 2, Practice 6.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class YoungestAndTallest {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Amar's age and height: ");
        int amarAge = input.nextInt();
        double amarHeight = input.nextDouble();
        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = input.nextInt();
        double akbarHeight = input.nextDouble();
        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = input.nextInt();
        double anthonyHeight = input.nextDouble();
        input.close();

        // Compare each age with both other ages (including ties).
        if (amarAge <= akbarAge && amarAge <= anthonyAge) {
            System.out.println("Youngest: Amar");
        }
        if (akbarAge <= amarAge && akbarAge <= anthonyAge) {
            System.out.println("Youngest: Akbar");
        }
        if (anthonyAge <= amarAge && anthonyAge <= akbarAge) {
            System.out.println("Youngest: Anthony");
        }

        // Compare each height with both other heights (including ties).
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) {
            System.out.println("Tallest: Amar");
        }
        if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) {
            System.out.println("Tallest: Akbar");
        }
        if (anthonyHeight >= amarHeight && anthonyHeight >= akbarHeight) {
            System.out.println("Tallest: Anthony");
        }
    }
}
