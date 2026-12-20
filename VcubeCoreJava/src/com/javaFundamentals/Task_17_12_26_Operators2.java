package com.javaFundamentals;

import java.util.Scanner;

/*
Java (Bitwise Operators):-

1. Write a Java program to swap two integer numbers without using a temporary variable. 
Use bitwise operator to swap the values. 
Read two numbers from the user and display the values before and after swapping.

2. Write a Java program to check whether a given number is even or odd using the bitwise operator.
*/
public class Task_17_12_26_Operators2 {

	public static void main(String[] args) {
		//1st Ques ans
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A value: ");
		int a=sc.nextInt();
		System.out.println("Enter B value: ");
		int b=sc.nextInt();
		
		//swaping two varibales using bitwise & and | operators 
		System.out.println("values before swapping"+"a: "+a+" "+"b: "+b);
		a=a^b;
		b=a^b;
		a=a^b;
		
		
		
		
		System.out.println("values After swapping"+"a: "+a+" "+"b: "+b);
		
		//2nd ques ans
		
		if((a&1)==1) {
			System.out.println("odd");
		}
		else {
			System.out.println("even");
		}
	}

}
