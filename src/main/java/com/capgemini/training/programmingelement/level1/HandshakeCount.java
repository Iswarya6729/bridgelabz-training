package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

/**
 * Calculates the maximum possible handshakes among students.
 * Programming Elements - Level 1.
 *
 * @author Iswarya S
 * @since 22-12-2026
 */
public class HandshakeCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();
        input.close();

        // Exclude each student and count each pair only once.
        int self = 1;
        int pairSize = 2;
        long handshakes = (long)numberOfStudents * (numberOfStudents - self)
                / pairSize;

        System.out.println(
                "Maximum possible handshakes: " +
                handshakes);
    }
}
