package com.capgemini.training.programmingelement.level1;

/**
 * Calculates the approximate volume of Earth in cubic kilometers and cubic miles.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class EarthVolume {
    public static void main(String[] args) {
        // Cube the distance factor when converting volume.
        double radiusKm = 6378;
        double kmPerMile = 1.6;
        double sphereFactor = 4.0 / 3.0;
        double cubicKm = sphereFactor * Math.PI * radiusKm * radiusKm *
                radiusKm;
        double cubicMiles = cubicKm / (kmPerMile * kmPerMile * kmPerMile);

        System.out.println(
                "The volume of Earth in cubic kilometers is " +
                cubicKm +
                " and in cubic miles is " +
                cubicMiles);
    }
}
