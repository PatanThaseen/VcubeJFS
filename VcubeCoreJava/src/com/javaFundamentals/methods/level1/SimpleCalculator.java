package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class SimpleCalculator {

    // 1. Add two numbers
    double add(double a, double b) {
        return a + b;
    }

    // 2. Subtract two numbers
    double subtract(double a, double b) {
        return a - b;
    }

    // 3. Multiply two numbers
    double multiply(double a, double b) {
        return a * b;
    }

    // 4. Divide two numbers
    double divide(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        System.out.println("\n1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("\nEnter your choice: ");
        int choice = sc.nextInt();

        SimpleCalculator calc = new SimpleCalculator();

        switch (choice) {
            case 1:
                System.out.println("\nAddition Result: " + calc.add(num1, num2));
                break;
            case 2:
                System.out.println("\nSubtraction Result: " + calc.subtract(num1, num2));
                break;
            case 3:
                System.out.println("\nMultiplication Result: " + calc.multiply(num1, num2));
                break;
            case 4:
                // Check for division by zero before calling divide()
                if (num2 == 0) {
                    System.out.println("\nError: Cannot divide by zero.");
                } else {
                    System.out.println("\nDivision Result: " + calc.divide(num1, num2));
                }
                break;
            default:
                System.out.println("\nInvalid choice! Please select a number between 1 and 4.");
        }

        sc.close();
    }
}

