package com.capgemini.training.methods.day8;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class ModularCalculator {
    public static double add(double first, double second) {
        return first + second;
    }
    public static double subtract(double first, double second) {
        return first - second;
    }
    public static double multiply(double first, double second) {
        return first * second;
    }
    public static double divide(double first, double second) {
        if (second == 0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return first / second;
    }

    public static double calculate(double first, double second, String op) {
        if (!Double.isFinite(first) || !Double.isFinite(second)) {
            throw new IllegalArgumentException("Enter finite numbers.");
        }
        return switch (op) {
            case "+" -> add(first, second);
            case "-" -> subtract(first, second);
            case "*" -> multiply(first, second);
            case "/" -> divide(first, second);
            default -> throw new IllegalArgumentException("Invalid operator.");
        };
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter two numbers: ");
            double first = input.nextDouble();
            double second = input.nextDouble();
            System.out.print("Enter operator (+, -, *, /): ");
            String operator = input.next();
            double result = calculate(first, second, operator);
            System.out.println("Result: " + result);
        } catch (IllegalArgumentException | NoSuchElementException e) {
            System.err.println("Invalid input: " + e.getMessage());
        }
    }
}
