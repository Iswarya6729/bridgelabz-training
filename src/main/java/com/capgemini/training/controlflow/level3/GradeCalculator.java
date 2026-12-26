package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Calculate PCM average, grade and remarks.
 * Control Flow - Level 3, Practice 3.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class GradeCalculator {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter physics, chemistry and maths marks: ");
        double physics = input.nextDouble();
        double chemistry = input.nextDouble();
        double maths = input.nextDouble();
        input.close();

        // Ensure each mark is between zero and one hundred.
        final int MAX_MARK = 100;
        final int SUBJECT_COUNT = 3;
        if (physics < 0 || physics > MAX_MARK || chemistry < 0
                || chemistry > MAX_MARK || maths < 0 || maths > MAX_MARK) {
            System.out.println("Marks must be from 0 to 100.");
            return;
        }
        double average = (physics + chemistry + maths) / SUBJECT_COUNT;
        String grade;
        String remarks;

        // Set grade boundaries from the supplied table.
        final int GRADE_A_MIN = 80, GRADE_B_MIN = 70, GRADE_C_MIN = 60;
        final int GRADE_D_MIN = 50, GRADE_E_MIN = 40;

        // Assign the grade according to the supplied grade table.
        if (average >= GRADE_A_MIN) {
            grade = "A";
            remarks = "Level 4, above agency-normalized standards";
        } else if (average >= GRADE_B_MIN) {
            grade = "B";
            remarks = "Level 3, at agency-normalized standards";
        } else if (average >= GRADE_C_MIN) {
            grade = "C";
            remarks = "Level 2, below, but approaching agency-normalized standards";
        } else if (average >= GRADE_D_MIN) {
            grade = "D";
            remarks = "Level 1, well below agency-normalized standards";
        } else if (average >= GRADE_E_MIN) {
            grade = "E";
            remarks = "Level 1-, too below agency-normalized standards";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display the average and grade.
        System.out.println("Average Mark = " + average + "%");
        System.out.println("Grade = " + grade);
        System.out.println("Remarks = " + remarks);
    }
}
