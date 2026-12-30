package com.controlflowstatements.loopingstatements.practise;

import java.util.Scanner;

public class Level2 {

	boolean isPrime;

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// 11. Find the multiplication table of a given number.
		System.out.println("Enter a number for multiplication table ");
		int n=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(n+"X"+i+"="+n*i);
		}
		// 12. Find the factorial of a number.
		int factorial=1;
		System.out.println("Enter a number to calculate the factorial of it: ");
		int n1=sc.nextInt();
		for(int i=1;i<=n1;i++) {
			factorial=factorial*i;
		}
		System.out.println(factorial);
		// 13. Count how many numbers are divisible by 3 between 1 and N.
		int count=0;
		for(int i=1;i<10;i++) {
			if(i%3==0) {
				count++;
			}
		}
		System.out.println("Count of numbers divisible by 3 between 1 and 10 is :"+count);
		// 14. Find the sum of squares of numbers from 1 to N.
		int sumOfSquares=0;
		for(int i=1;i<10;i++) {
			sumOfSquares=sumOfSquares+(i*i);
		}
		System.out.println("The sum of squares of numbers from 1 to 10 is: "+sumOfSquares);
		// 15. Find the sum of cubes of numbers from 1 to N.
		int sumOfCubes = 0;
		for (int i = 1; i <= 10; i++) {
		    sumOfCubes = sumOfCubes + (i * i * i);
		}
		System.out.println("The sum of cubes of numbers from 1 to 10 is: "+sumOfCubes);
		// 16. Find the average of numbers from 1 to N.
		int sum=0;
		for (int i = 1; i <= 10; i++) {
		    sum = sum + i;
		}
		double average=sum/10;
		System.out.println("Average is: "+average);
		
		// 17. Find the largest number among N user-entered numbers.
		int max=0;
		for(int i=0;i<10;i++) {
			System.out.println("Enter a number: ");
			int num=sc.nextInt();
			if(num>max) {
				max=num;
			}
		}
		System.out.println("largest number among 10 user-entered numbers is: "+max);
		// 18. Find the smallest number among N user-entered numbers.
		int min=0;
		for(int i=0;i<10;i++) {
			System.out.println("Enter a number: ");
			int num=sc.nextInt();
			if(num<min) {
				min=num;
			}
		}
		System.out.println("Smallest number among 10 user-entered numbers is: "+min);
		//	19. Check whether a number is prime.
		int number=5;
		boolean isPrime=true;

		if(number<=1) {
			System.out.println("Not a prime number");
		}
		else {
			for(int i=2;i<number;i++) {
				if(number%i==0) {
					isPrime=false;
				}	
			}
			if(isPrime) {			
				System.out.println(number+" is a prime number");
			}
			else {
				System.out.println(number+" is a not prime number");
			}
		}
		
		
		// 20. Print all prime numbers between 1 and N.
		int start=10,end=50;
		for(int i=start;i<=end;i++) {
			int c=0;
			for(int j=2;j<=i;j++) {
				if(i%j==0) {
					c++;
				}
				if(c==2) {
					System.out.println(i);
				}
			}
		}
	}

}
