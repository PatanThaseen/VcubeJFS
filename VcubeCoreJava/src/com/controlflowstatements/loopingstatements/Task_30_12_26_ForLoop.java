package com.controlflowstatements.loopingstatements;

import java.util.Scanner;

/*1. Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).

2. Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).*/
public class Task_30_12_26_ForLoop {
	
	// 1. Given an integer n (e.g., n = 5), print its multiplication table up to 10 (e.g., 5 x 1 = 5).
	static void printMulTable(int n) {
		System.out.println("The multiplication table of "+n+"is:");
		for(int i=1;i<=10;i++) {
			System.out.println(n+"X"+i+"="+n*i);
		}
	}
	
	// 2. Given a positive integer n (e.g., n = 5), calculate its factorial (5 * 4 * 3 * 2 * 1 = 120).*/
	static int findfactorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact=fact*i;
		}
		return fact;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		// 1st ques calling
		printMulTable(n);
		
		// 2nd ques calling
		System.out.println("The factorial of "+n+" is: "+findfactorial(n));
	}

}
