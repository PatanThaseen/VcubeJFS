package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class ClassP_23_12_26_SwitchCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String yn = "";
		
		do {
			System.out.println("Enter a number ");
			int a = sc.nextInt();

			System.out.println("Enter another number");
			int b = sc.nextInt();

			System.out.println("Enter a symbol like + - * / % ");
			String symb = sc.next();

			switch (symb) {
			case "+" -> System.out.println("Sum of two numbers : " + (a + b));
			case "-" -> System.out.println("Difference of two numbers : " + (a - b));
			case "*" -> System.out.println("Product of two numbers : " + a * b);
			case "/" -> System.out.println("Quotient of two numbers : " + a / b);
			case "%" -> System.out.println("Reminder of two numbers : " + a % b);
			default -> System.out.println("Invalid Symbol to proceed !!");
			}
			
			System.out.println("Do you want to continue ..? Click Y for yes N for No ");
			yn = sc.next();
			
		}while(yn.equalsIgnoreCase("y"));
		
		System.out.println("EXIT from the calculation !!");
		
		sc.close();
		
		}
}

