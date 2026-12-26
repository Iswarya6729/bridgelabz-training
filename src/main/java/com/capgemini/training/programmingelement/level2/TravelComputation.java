package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

/**
 * Calculates total distance and travel time for a two-stage journey.
 * Programming Elements - Level 2.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = input.nextLine();
        System.out.print("Enter from city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter to city: ");
        String toCity = input.nextLine();
        System.out.print("Enter first miles: ");
        double firstMiles = input.nextDouble();
        System.out.print("Enter second miles: ");
        double secondMiles = input.nextDouble();
        System.out.print("Enter first minutes: ");
        int firstMinutes = input.nextInt();
        System.out.print("Enter second minutes: ");
        int secondMinutes = input.nextInt();
        input.close();

        // Calculate the result for travel computation.
        double totalDistance = firstMiles + secondMiles;
        int totalTime = firstMinutes + secondMinutes;

        System.out.println(
                name +
                " travels from " +
                fromCity +
                " to " +
                toCity +
                " via " +
                viaCity +
                ". Total distance: " +
                totalDistance +
                " miles. Total time: " +
                totalTime +
                " minutes.");
    }
}
