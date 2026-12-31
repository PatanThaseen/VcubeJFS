package com.controlflowstatements.loopingstatements;

/*1. Given a positive integer n (e.g., n = 10), calculate the sum of all even numbers from 1 to n using a for loop.
Output: 30.*/

public class Task_31_12_26_ForLoop {
	static int sumOfNEvenNums(int n) {
		int sum=0;
		for(int i=2;i<=n;i++) {
			if(i%2==0) {
				sum=sum+i;
			}
		}
		return sum;
	}
	public static void main(String[] args) {
		System.out.println("Sum of N Even numbers: "+sumOfNEvenNums(10));
	}

}
