package com.javaFundamentals;

import java.util.Scanner;

/*
Write a Java program to swap two numbers using a temporary variable. 
Read two numbers from the user and display the values before and after swapping.
*/
public class Task_16_12_26_Operators1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A value: ");
		int a=sc.nextInt();
		System.out.println("Enter B value: ");
		int b=sc.nextInt();
		
		System.out.println("values before swapping"+"a: "+a+" "+"b: "+b);
		// using temporary variable
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println("values after swapping "+"a: "+a+" "+"b: "+b);
		
		// without using temporary variable
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("values after swapping "+"a: "+a+" "+"b: "+b);
		
		
		
	}

}
