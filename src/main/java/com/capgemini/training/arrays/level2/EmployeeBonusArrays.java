package com.capgemini.training.arrays.level2;

import java.util.Scanner;

// Calculate salaries and bonuses for ten Zara employees.
public class EmployeeBonusArrays {
    public static void main(String[] args) {
        // Create a Scanner to read user input.
        Scanner input = new Scanner(System.in);

        // Define the employee count, service threshold and bonus rates.
        final int EMPLOYEE_COUNT = 10;
        final double SERVICE_THRESHOLD = 5.0;
        final double LONG_SERVICE_RATE = 0.05;
        final double SHORT_SERVICE_RATE = 0.02;
        double[] salaries = new double[EMPLOYEE_COUNT];
        double[] yearsOfService = new double[EMPLOYEE_COUNT];
        double[] bonuses = new double[EMPLOYEE_COUNT];
        double[] newSalaries = new double[EMPLOYEE_COUNT];

        // Read valid salary and service values; retry invalid entries.
        for (int i = 0; i < salaries.length; i++) {
            System.out.println("Employee " + (i + 1));
            salaries[i] = readInRange(input, "Salary: ", 0, Double.MAX_VALUE);
            yearsOfService[i] = readInRange(input, "Years of service: ",
                                            0, Double.MAX_VALUE);
        }

        // Calculate individual bonuses, new salaries and company totals.
        double totalBonus = 0, totalOldSalary = 0, totalNewSalary = 0;
        for (int i = 0; i < salaries.length; i++) {
            double rate = yearsOfService[i] > SERVICE_THRESHOLD
                    ? LONG_SERVICE_RATE : SHORT_SERVICE_RATE;
            bonuses[i] = salaries[i] * rate;
            newSalaries[i] = salaries[i] + bonuses[i];
            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
            System.out.printf(java.util.Locale.US,
                    "Employee %d: Old %.2f, Bonus %.2f, New %.2f%n",
                    i + 1, salaries[i], bonuses[i], newSalaries[i]);
        }
        if (!Double.isFinite(totalNewSalary)) {
            fail("Total salary exceeds the available numeric range.");
        }
        // Display the total payout and combined salaries.
        System.out.printf(java.util.Locale.US, "Total bonus = %.2f%n", totalBonus);
        System.out.printf(java.util.Locale.US,
                "Total old salary = %.2f%n", totalOldSalary);
        System.out.printf(java.util.Locale.US,
                "Total new salary = %.2f%n", totalNewSalary);

        // Close the Scanner after finishing.
        input.close();
    }

    // Display an error and stop with a nonzero exit status.
    private static void fail(String message) {
        System.err.println("Invalid input: " + message);
        System.exit(1);
    }

    // Keep asking until a finite number in the required range is entered.
    private static double readInRange(Scanner input, String prompt,
                                      double minimum, double maximum) {
        while (true) {
            System.out.print(prompt);
            if (!input.hasNext()) {
                fail("No more input.");
            }
            if (input.hasNextDouble()) {
                double value = input.nextDouble();
                if (Double.isFinite(value) && value >= minimum
                        && value <= maximum) {
                    return value;
                }
            } else {
                input.next(); // Discard an invalid token.
            }
            System.err.println("Invalid value. Enter again.");
        }
    }
}
