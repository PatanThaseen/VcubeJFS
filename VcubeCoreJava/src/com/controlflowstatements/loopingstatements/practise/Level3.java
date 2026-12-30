package com.controlflowstatements.loopingstatements.practise;

public class Level3 {
	static int countNoOfDigits(int n) {
		if(n == 0) return 1;
		int count=0;
//		while(n>0) {
//			n=n/10;
//			count++;
//		}
		for(;n>0;n/=10) {
			count++;
		}
		return count;
	}
	
	static int sumOfDigits(int n) {
		int sum=0;
		for(;n>0;n/=10) {
			sum+=(n%10);
		}
		return sum;
	}
	
	static int productOfDigits(int n) {
		int product=1;
		for(;n>0;n/=10) {
			product*=(n%10);
		}
		return product;
	}
	
	static int reverseANum(int n) {
		int reversedNum=0;
		for(;n>0;n=n/10) {
			reversedNum=reversedNum*10+(n%10);
		}
		return reversedNum;
	}
	
	static boolean isPalindromeNum(int n) {
		boolean isPalindrome=false;
		int reversedNum=reverseANum(n);
		if(n==reversedNum) {
			return true;
		}
		return isPalindrome;
	}
	
	static boolean isArmstrongNum(int n) {
		boolean isArmstrong=false;
		int temp=n;
		int digitsCount=countNoOfDigits(n);
		int sum=0;
		for(;temp>0;temp/=10) {
			sum=sum+((int)Math.pow(temp%10, digitsCount));
		}
		if(sum==n) isArmstrong=true;
		return isArmstrong;
	}
	
	static boolean isPerfectNum(int n) {
		boolean isPerfect=false;
		int sumOffactors=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sumOffactors=sumOffactors+i;
			}
		}
		if(sumOffactors==n) isPerfect=true;
		return isPerfect;
	}
	
	static boolean isStrongNum(int n) {
		boolean isStrong=false;
		int temp=n;
		int sumOfFactorials=0;
		for(;n>0;n/=10) {
			int fact=1;
			int dig=n%10;
			for(int i=1;i<=dig;i++) {
				fact=fact*i;
			}
			sumOfFactorials=sumOfFactorials+fact;
		}
		if(sumOfFactorials==temp) {
			isStrong=true;
		}
		return isStrong;
	}
	
	static int largestDigInANum(int n) {
		int max=n%10;
		for(;n>0;n/=10) {
			int digit=n%10;
			if(digit>max) {
				max=digit;
			}
		}
		return max;
	}
	
	static int smallestDigInANum(int n) {
		int min=n%10;
		for(;n>0;n/=10) {
			int digit=n%10;
			if(digit<min) {
				min=digit;
			}
		}
		return min;
	}
	public static void main(String[] args) {
		// 21. Count the number of digits in a given number.
		int c=countNoOfDigits(43422);
		System.out.println("Count of the digits is: "+c);
		
		// 22. Find the sum of digits of a number.
		int sum=sumOfDigits(12345);
		System.out.println("Sum of Digits of number is: "+sum);
		
		// 23. Find the product of digits of a number.
		System.out.println("The product of the num is: "+productOfDigits(1235));
		
		// 24. Reverse a number.
		System.out.println("The reversed number is: "+reverseANum(1234));
		
		// 25. Check whether a number is a palindrome.
		System.out.println("Is the num Palindrome: "+isPalindromeNum(1112111));
		
		// 26. Check whether a number is an Armstrong number.
		// what is a armstrong number:An Armstrong number (also called a narcissistic number)
		//is a number that equals the sum of its own digits,
		//each raised to the power of the total number of digits
		System.out.println("Is the num Armstrong: "+isArmstrongNum(9474));
		
		
		// 27. Check whether a number is a perfect number.
		//Perfect Number: A perfect number is a positive whole number that equals the sum of its proper divisors (all positive factors excluding the number itself).
		//For example, 6 has proper divisors 1, 2,3 and 6, and 1 + 2 + 3 = 6.
		System.out.println("Is Perfect number: "+isPerfectNum(28));
		
		
		// 28. Check whether a number is a strong number.
		// Strong number:A strong number (also called a Krishnamurthy number or factorion) 
		//is a number where the sum of the factorials of its digits equals the number itself
		System.out.println(isStrongNum(145));
		
		// 29 – Find the largest digit in a number
		int largest=largestDigInANum(123895);
		System.out.println(largest);
		
		// 30 – Find the smallest digit in a number
		int smallest=smallestDigInANum(345672);
		System.out.println(smallest);
		
	}

}
