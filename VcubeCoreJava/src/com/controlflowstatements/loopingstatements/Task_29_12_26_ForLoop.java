package com.controlflowstatements.loopingstatements;

import java.util.Scanner;

public class Task_29_12_26_ForLoop {
	
	static int sumOfNums(int n) {
		int sumOfNNaturalNums=0;
		for(int i=0;i<=n;i++) {
			sumOfNNaturalNums+=i;
		}
		return sumOfNNaturalNums;
		}
		
		static void printOdd(int n) {
			for(int i=1;i<=n;i++) {
				if(i%2==0) {
					System.out.println(i+" is odd");
				}
			}
		}
		
		static void printEven(int n) {
			for(int i=2;i<=n;i++) {
				if(i%2==1) {
					System.out.println(i+" is even");
				}
			}
		}
		
		static void findFactors(int n) {
			for(int i=1;i<n/2;i++) {
				if(n%i==0) {
					System.out.println(i);
				}
			}
			System.out.println(n);
		}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// 1.Write a Java program to calculate the sum of the first N natural numbers.
		System.out.println("Enter a number");
		int n1=sc.nextInt();
		int sumOfNNaturalNums=sumOfNums(n1);
		System.out.println("sum of the first "+n1+ " natural numbers is: "+sumOfNNaturalNums);
		
		// 2.Write a Java program to print even and odd numbers separately from 1 to N.
		System.out.println("Enter a number");
		int n2=sc.nextInt();
		printEven(n2);
		printOdd(n2);
		
		// 3.Write a Java program to find all factors of a given number.
		System.out.println("Enter a number");
		int num=sc.nextInt();
		findFactors(num);
		
		sc.close();

	}

}
