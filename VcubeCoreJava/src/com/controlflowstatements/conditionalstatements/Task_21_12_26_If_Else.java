package com.controlflowstatements.conditionalstatements;

import java.util.Scanner;

/*
1. Take an integer input and print "Positive" if the number is greater than zero. if the number is less than zero print "negative".

2. Store a hardcoded string "Java123". Take a string input and print "Access Granted" if both strings match.

3. Given an integer, print "Even" if it is divisible by 2 else print "odd"
*/
public class Task_21_12_26_If_Else {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		//1st answer
		System.out.println("Enter the number");
		int num=sc.nextInt();
		if(num==0) System.out.println("The number is zero");
		
		if(num>0) {
			System.out.println("The number is Positive!!");
		}
		else {
			System.out.println("The number is negative!!");
		}
		
		//2nd
		String str="Java123";
		System.out.println("Enter the String value:");
		sc.nextLine();
		String input=sc.nextLine();
		if(str.equals(input)) {
			System.out.println("Access Granted");
		}
		else {
			System.out.println("Access Denied");
		}
		
		//3rd
		System.out.println("Enter the number");
		int n=sc.nextInt();
		if(n%2==0) {
			System.out.println("Even");
		}
		else {
			System.out.println("Odd");
		}
		
		sc.close();
	}

}
