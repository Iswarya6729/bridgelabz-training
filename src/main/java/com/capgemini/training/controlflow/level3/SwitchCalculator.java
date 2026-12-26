package com.capgemini.training.controlflow.level3;

import java.util.Scanner;

/**
 * Perform arithmetic using switch case.
 * Control Flow - Level 3, Practice 10.
 *
 * @author Iswarya S
 * @since 23-12-2026
 */
public class SwitchCalculator {
    public static void main(String[] args) {
        // Read input values.
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number, second number and operator: ");
        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();
        input.close();

        // Select the operation using the input operator.
        double result;
        switch (op) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                // Reject division by zero before calculating.
                if (second == 0.0) {
                    System.out.println("Cannot divide by zero.");
                    return;
                }
                result = first / second;
                break;
            default:
                System.out.println("Invalid Operator");
                return;
        }

        // Display the result of the chosen arithmetic operation.
        System.out.println("Result = " + result);
    }
}
