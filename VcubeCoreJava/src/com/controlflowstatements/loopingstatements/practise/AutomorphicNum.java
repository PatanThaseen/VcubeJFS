package com.controlflowstatements.loopingstatements.practise;

public class AutomorphicNum {
	//method1->using strings
	static boolean isAutomorphicNum1(int n) {
		boolean isAutomorphic=false;
		int numSquare=n*n;
		String s1=String.valueOf(n);
		String s2=String.valueOf(numSquare);
		if(s2.endsWith(s1)) {
			isAutomorphic=true;
		}
		return isAutomorphic;
	}
	
	//method2->using for loop
	static boolean isAutomorphicNum2(int n) {
		//counting the digits of number
		int count=0;
		int temp=n;
		for(;temp>0;temp/=10) {
			count++;
		}
		
		//finding the square of given number
		int squareOfNum=n*n;
		
		//finding the divisor to divide the square with to get the remainder
		int divisor=1;
//		for(int i=1;i<=count;i++) {
//			divisor=divisor*10;
//		}
		divisor=(int)Math.pow(10,count);
		return squareOfNum%divisor==n;
	}
	public static void main(String[] args) {
		// 31. Check whether a number is an Automorphic Number
		/*
		 * What is an Automorphic Number?
		 * 
		 * A number whose square ends with the same number.
		 * 
		 * Examples: - Input: 25 → Square = 625 → true - Input: 76 → Square = 5776 →
		 * true - Input: 7 → Square = 49 → false
		 */
		System.out.println(isAutomorphicNum1(12));
		System.out.println(isAutomorphicNum2(625));
	}

}
