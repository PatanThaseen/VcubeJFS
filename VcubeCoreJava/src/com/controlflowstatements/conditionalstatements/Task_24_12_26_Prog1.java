package com.controlflowstatements.conditionalstatements;

import java.util.Scanner;

//1. Take an integer (1 to 7) and print the corresponding day name (e.g., 1 -> Monday). 
//Handle invalid numbers in the default block.

public class Task_24_12_26_Prog1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the day Number: ");
		int dayNo=sc.nextInt();
		
		switch(dayNo) {
		case 1-> System.out.println("Monday");
		case 2-> System.out.println("Tuesday");
		case 3-> System.out.println("Wednesday");
		case 4-> System.out.println("Thursday");
		case 5-> System.out.println("Friday");
		case 6-> System.out.println("Satuarday");
		case 7-> System.out.println("Sunday");
		default -> System.out.println("Enter a valid day number(1-7)");
		}
	}

}
