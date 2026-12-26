package com.capgemini.training.controlflow.level1;

import java.util.Scanner;

/**
 * Rocket countdown using a while loop.
 * Control Flow - Level 1, Practice 8.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class CountdownWhile {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter countdown: ");
        int counter = input.nextInt();
        input.close();

        // Reject a countdown that cannot reach one.
        if (counter < 1) {
            System.out.println("Enter a positive countdown.");
            return;
        }

        // Print each number in descending order.
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }
    }
}
