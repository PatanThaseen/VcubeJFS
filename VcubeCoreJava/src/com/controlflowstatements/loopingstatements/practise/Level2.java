package com.controlflowstatements.loopingstatements.practise;

import java.util.Scanner;

public class Level2 {

	static boolean isPrimeNum(int n) {
		boolean isPrime=true;

		if(n<=1) {
			return false;
		}
		else {
			//*important*
			// here we have written i=2 because we want to start checking from 3,as initially the loop 
			// condition turns to false in 1st iteration when 2<2 and the isPrime var is still true, so 2 is prime
			// and starts checking from 3 to n-1 
			// because n%n==0 will be true so we want to skip the number dividing with itself and diving with 1 so we start with 2 and end with n-1
			
			for(int i=2;i<n;i++) {
				if(n%i==0) {
					isPrime=false;
				}	
			}
		}
		return isPrime;
	}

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
		double average=sum/10.0;
		System.out.println("Average is: "+average);
		
		// 17. Find the largest number among N user-entered numbers.
		System.out.print("How many numbers? ");
		int n3 = sc.nextInt();

		System.out.print("Enter number 1: ");
		int max = sc.nextInt(); // First number becomes initial max

		for (int i = 2; i <= n3; i++) {
		    System.out.print("Enter number " + i + ": ");
		    int num = sc.nextInt();

		    if (num > max) {
		        max = num;
		    }
		}

		System.out.println("Largest number: " + max);
		// 18. Find the smallest number among N user-entered numbers.
		System.out.print("How many numbers? ");
		int n2 = sc.nextInt();

		System.out.print("Enter number 1: ");
		int min = sc.nextInt(); // First number becomes initial min

		for (int i = 2; i <= n2; i++) {
		    System.out.print("Enter number " + i + ": ");
		    int num = sc.nextInt();
		    
		    if (num < min) {
		        min = num;
		    }
		}

		System.out.println("Smallest number: " + min);
		// 19. Check whether a number is prime.
		int n5=sc.nextInt();
		System.out.println(isPrimeNum(n5));
		
		// 20. Print all prime numbers between 1 and N.
		System.out.println("Enter the end number");
		int n6=sc.nextInt();
		for(int i=1;i<=n6;i++) {
			if(isPrimeNum(i)) {
				System.out.println(i+"is prime");
			}
		}
		
		
		
	}

}
