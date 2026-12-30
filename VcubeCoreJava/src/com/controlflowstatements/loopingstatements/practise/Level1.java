package com.controlflowstatements.loopingstatements.practise;

import java.util.Scanner;

/*1. Print numbers from 1 to 10.
2. Print numbers from 10 to 1.
3. Print even numbers from 1 to 50.
4. Print odd numbers from 1 to 50.
5. Print multiples of 5 from 1 to 100.
6. Print numbers from 1 to N (N entered by the user).
7. Print numbers between two user-given numbers.
8. Print the sum of numbers from 1 to N.
9. Print the sum of even numbers from 1 to N.
10. Print the sum of odd numbers from 1 to N.*/
public class Level1 {

	public static void main(String[] args) {
		// 1. Print numbers from 1 to 10.
		for(int i=1;i<=10;i++) {
			System.out.println(i);
		}
		// 2. Print numbers from 10 to 1.
		for(int i=10;i>=10;i--) {
			System.out.println(i);
		}
		
		// 3. Print even numbers from 1 to 50.
		for(int i=0;i<=50;i+=2) {
			System.out.println(i);
		}
		// 4. Print odd numbers from 1 to 50.
		for(int i=1;i<=50;i+=2) {
			System.out.println(i);
		}
		// 5. Print multiples of 5 from 1 to 100.
		for(int i=0;i<=100;i++) {
			if(i%5==0)
				System.out.println(i);
		}
		// 6. Print numbers from 1 to N (N entered by the user).
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n value");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			System.out.println(i);
		}
		// 7. Print numbers between two user-given numbers.
		System.out.println("Enter n1 value");
		int n1=sc.nextInt();
		System.out.println("Enter n2 value");
		int n2=sc.nextInt();
		for(int i=n1;i<=n2;i++) {
			System.out.println(i);
		}
		// 8. Print the sum of numbers from 1 to N.
		int sum=0;
		for(int i=1;i<=10;i++) {
			sum=sum+i;
		}
		System.out.println("Sum of 1st 10 natural numbers is:"+sum);
		// 9. Print the sum of even numbers from 1 to N.
		int sumOfEven=0;
		for(int i=0;i<10;i+=2) {
			sumOfEven+=i;
		}
		System.out.println("Sum of 1st 10 even natural numbers is:"+sumOfEven);
		// 10. Print the sum of odd numbers from 1 to N.
		int sumOfOdd=0;
		for(int i=1;i<10;i+=2) {
			sumOfOdd+=i;
		}
		System.out.println("Sum of 1st 10 odd natural numbers is:"+sumOfOdd);
		
	}

}
