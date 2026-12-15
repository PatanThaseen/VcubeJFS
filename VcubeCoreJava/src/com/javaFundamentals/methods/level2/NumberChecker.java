package com.javaFundamentals.methods.level2;

import java.awt.Event;
import java.util.Scanner;

public class NumberChecker {
	boolean isEven(int n) {
		if(n%2==0) {
			return true;
		}
		return false;
	}
	
	boolean isOdd(int n) {
		if(n%2!=0) {
			return true;
		}
		return false;
	}
	
	boolean isPrime(int n) {
		if(n<=1) return false;
		for(int i=2;i*i<=n;i++) {
			if(n%i==0) {
				return false;
			}
		}
		return true;
	}
	void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n=sc.nextInt();
		System.out.println("Is Even: "+isEven(n));
		System.out.println("Is Odd: "+isOdd(n));
		
		System.out.println("Is Prime: "+isPrime(n));
		
		
		
	}

}
