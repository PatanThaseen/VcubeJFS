package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class AreaCalculator {

    // 1. Circle Area: π*r*r
    double calculateCircleArea(double radius) {
        return Math.PI * radius * radius;
    }

    // 2. Rectangle Area: length * breadth
    double calculateRectangleArea(double length, double breadth) {
        return length * breadth;
    }

    // 3. Triangle Area: 0.5 * base * height
    double calculateTriangleArea(double base, double height) {
        return 0.5 * base * height;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Area Calculator!!!");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        AreaCalculator calc = new AreaCalculator();

        switch (choice) {
            case 1:
                System.out.print("Enter radius: ");
                double radius = sc.nextDouble();
                System.out.println("Area of Circle: " + calc.calculateCircleArea(radius));
                break;

            case 2:
                System.out.print("Enter length: ");
                double length = sc.nextDouble();
                System.out.print("Enter breadth: ");
                double breadth = sc.nextDouble();
                System.out.println("Area of Rectangle: " + calc.calculateRectangleArea(length, breadth));
                break;

            case 3:
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter height: ");
                double height = sc.nextDouble();
                System.out.println("Area of Triangle: " + calc.calculateTriangleArea(base, height));
                break;

            default:
                System.out.println("Invalid choice! Please select 1, 2, or 3.");
        }

        sc.close();
    }
}
