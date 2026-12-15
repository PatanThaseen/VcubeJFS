package com.javaFundamentals;

public class Task_08_12_26_Methods {

	double add(double a, double b) {
		return a + b;
	}

	double sub(double a, double b) {
		return a - b;
	}

	double mul(double a, double b) {
		return a * b;
	}

	double div(double a, double b) {
		return a / b;
	}

	public static void main(String[] args) {
		Task_08_12_26_Methods obj1 = new Task_08_12_26_Methods();

		double addition = obj1.add(10, 20);
		double subtraction = obj1.sub(addition, 10);
		double multiplication = obj1.mul(subtraction, 5);
		double division = obj1.div(multiplication, 4);

		System.out.println("Addition: " + addition);
		System.out.println("Subtraction: " + subtraction);
		System.out.println("Multiplication: " + multiplication);
		System.out.println("Division: " + division);
	}
}
