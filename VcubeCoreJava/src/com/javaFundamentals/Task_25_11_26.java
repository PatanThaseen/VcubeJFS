package com.javaFundamentals;
/*
1. Create a Java program for calculating the 2 values by different operations on different methods. 
Take 2 variables(a,b) on class level calculat on methods. */

public class Task_25_11_26 {
	static int a=10;
	static int b=20;
	static double add() {
		return a+b;
	}
	static double sub() {
		return a-b;
	}
	static double mul() {
		return a*b;
	}
	static double div() {
		return a/b;
	}
	static double mod() {
		return a%b;
	}
	public static void main(String[] args) {
		
		System.out.println("Addition: "+add());

		System.out.println("Subtraction: "+sub());

		System.out.println("Multiplication: "+mul());

		System.out.println("Division: "+div());
		
		System.out.println("Modulus: "+div());
		
	}

}
