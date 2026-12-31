package com.controlflowstatements.loopingstatements.practise;
/*Write a Java method to check whether a number is a Deficient Number using a for loop.

Example:

Input: 8

Proper divisors: 1, 2, 4

Sum = 7

Since 7 < 8, output is true.*/
public class DeficientNumber {
	static boolean isDeficientNumber(int n) {
		boolean isDeficient=false;
		int sumOffactors=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sumOffactors=sumOffactors+i;
			}
		}
		if(sumOffactors<n) isDeficient=true;
		return isDeficient;
	}
	
	public static void main(String[] args) {
		
	}

}
