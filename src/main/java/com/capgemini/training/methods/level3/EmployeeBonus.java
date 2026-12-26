package com.capgemini.training.methods.level3;

/**
 * Generate employee salaries and service and calculate bonuses.
 * @author Iswarya S
 * @since 26-12-2026
 */
public class EmployeeBonus {
    public static double[][] generateEmployeeData(int count) {
        final int MIN_SALARY = 10000, SALARY_RANGE = 90000;
        final int MAX_YEARS = 10, COLUMN_COUNT = 2;
        double[][] employees = new double[count][COLUMN_COUNT];
        for (double[] employee : employees) {
            employee[0] = MIN_SALARY + (int) (Math.random() * SALARY_RANGE);
            employee[1] = (int) (Math.random() * (MAX_YEARS + 1));
        }
        return employees;
    }

    // Exactly five years receives the lower rate because the upper rate is > 5.
    public static double[][] calculateNewSalaryAndBonus(double[][] employees) {
        final int THRESHOLD = 5, COLUMN_COUNT = 2;
        final double HIGH_RATE = 0.05, LOW_RATE = 0.02;
        double[][] results = new double[employees.length][COLUMN_COUNT];
        for (int i = 0; i < employees.length; i++) {
            double salary = employees[i][0], years = employees[i][1];
            double rate = years > THRESHOLD ? HIGH_RATE : LOW_RATE;
            double bonus = salary * rate;
            results[i][0] = salary + bonus;
            results[i][1] = bonus;
        }
        return results;
    }

    public static double[] calculateTotals(double[][] employees, double[][] results) {
        double oldTotal = 0, newTotal = 0, bonusTotal = 0;
        for (int i = 0; i < employees.length; i++) {
            oldTotal += employees[i][0];
            newTotal += results[i][0];
            bonusTotal += results[i][1];
        }
        return new double[]{oldTotal, newTotal, bonusTotal};
    }

    public static void displayReport(double[][] employees, double[][] results) {
        System.out.println("Employee\tYears\tOld salary\tNew salary\tBonus");
        for (int i = 0; i < employees.length; i++) {
            System.out.printf(java.util.Locale.US, "%d\t%.0f\t%.2f\t%.2f\t%.2f%n",
                    i + 1, employees[i][1], employees[i][0], results[i][0], results[i][1]);
        }
        double[] totals = calculateTotals(employees, results);
        System.out.printf(java.util.Locale.US, "Total old salary: %.2f%n", totals[0]);
        System.out.printf(java.util.Locale.US, "Total new salary: %.2f%n", totals[1]);
        System.out.printf(java.util.Locale.US, "Total bonus: %.2f%n", totals[2]);
    }

    public static void main(String[] args) {
        final int EMPLOYEE_COUNT = 10;
        double[][] employees = generateEmployeeData(EMPLOYEE_COUNT);
        double[][] results = calculateNewSalaryAndBonus(employees);
        displayReport(employees, results);
    }
}
