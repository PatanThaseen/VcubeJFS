package com.controlflowstatements.loopingstatements.practise;

/*Write a Java method to check whether a number is a Harshad Number using a for loop.
Harshad Number:A Harshad number (also known as a Niven number) 
It is a positive integer that is evenly divisible by the sum of its digits.
Example:
	- Input: 18
	- Sum of digits = 1 + 8 = 9
	- 18 % 9 == 0
	- Output: true
*/
public class HarshardNum {
	static boolean isHarshard(int n) {
		int temp=n;
		int sumOfDigits=0;
		for(;temp>0;temp/=10) {
			sumOfDigits=sumOfDigits+temp%10;
		}
		if(n<=0) return false;
		if(n%sumOfDigits==0) return true;
		return false;
	}
	public static void main(String[] args) {
		
		System.out.println("Is the number Harshard: "+isHarshard(0));
		
	}

}
