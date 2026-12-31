package com.controlflowstatements.loopingstatements.practise;

public class FibonacciProgramVariations {
	// Q1. Print the first N Fibonacci numbers
	static void printNFibonacciNumbers(int n) {
		if(n<=0) return;
		int n1=0;
		int n2=1;
		if (n == 1) {
	        System.out.println(n1);
	        return;
	    }
		System.out.print(n1+" "+n2);
		for(int i=1;i<=n-2;i++) {
			int n3=n1+n2;
			System.out.print(" "+n3);
			n1=n2;
			n2=n3;
		}
	}
	// Q2. Print the Nth Fibonacci number
	static int nthFibonacciNum(int n) {
		if(n<=0) return -1;
		if(n==1) return 0;
		if(n==2) return 1;
		int n1=0;
		int n2=1;
		int n3=n1+n2;
		for(int i=1;i<n-2;i++) {
			n1=n2;
			n2=n3;
			n3=n1+n2;
		}
		return n3;
	}
	//zero based indexing for nth fibonacci number
//	static int nthFibonacciNum(int n) {
//		if(n<0) return -1;
//		if(n==0) return 0;
//		int n1=0;
//		int n2=1;
//		int n3=n1+n2;
//		for(int i=0;i<n-2;i++) {
//			n1=n2;
//			n2=n3;
//			n3=n1+n2;
//		}
//		return n3;
//	}
	
	// Q3. Write a Java method to print all Fibonacci numbers up to a given limit N.
	//Input: N = 20
	//Output: 0 1 1 2 3 5 8 13
	//Remember: Here, N is the maximum value, not the number of terms.
	
	static void printFibonacciUpToLimitN(int n) {
		if(n<=0) return;
		int n1=0;
		int n2=1;
		System.out.print(n1+" "+n2);
		int n3=n1+n2;
		for(;n3<=n;) {
			System.out.print(" "+n3);
			n1=n2;
			n2=n3;
			n3=n1+n2;
		}
		
	}
	
	// Q4. Check whether a number is a Fibonacci number
	// Write a Java method to check whether a given number belongs to the Fibonacci series.
	
	static boolean isFibonacciNum(int n) {
		boolean isFibo=false;
		if(n<0) isFibo=false;
		if(n==0) isFibo=true;
		if(n==1) isFibo=true;
		int n1=0;
		int n2=1;
		int n3=n1+n2;
		for(;n3<=n;) {
			n1=n2;
			n2=n3;
			if(n3==n) {
				isFibo=true;
				break;
			}
			n3=n1+n2;
		}
		return isFibo;
	}
	
	/*
	 * Q5. Sum of the first N Fibonacci numbers 
	 * Write a Java method to calculate the sum of the first N Fibonacci numbers using a for loop.
	 * Example: Input: n = 5 Fibonacci series: 0 1 1 2 3
	 * Output: 7
	 */
	
	static long sumOfFirstNFibonacciNums(int n) {
		if(n<=0) return -1;
		if(n==1) return 0;
		long n1=0,n2=1;
		long sum=n1+n2;
		for(int i=3;i<=n;i++) {
			long n3=n1+n2;
			sum=sum+n3;
			n1=n2;
			n2=n3;
		}
		return sum;
	}
	
	/*
	 * Q6. Print Fibonacci numbers between two limits Write a Java method to print
	 * all Fibonacci numbers within a given range, including both limits.
	 
	 * Example: - Start = 5 - End = 30 - Output: 5 8 13 21
	 */
	//way1->using 2for loops
	static void fibonacciNumsBetweenTwoLimits1(int startNo,int endNo) {
		for(int i=startNo;i<=endNo;i++) {
			int n1=0,n2=1;
			int n3=n1+n2;
			for(;n3<=i;) {
				n1=n2;
				n2=n3;
				if(n3==i) {
					System.out.print(i+" ");
					break;
				}
				n3=n1+n2;
			}
		}
	}
	

	//way2->using 1for loops
	static void fibonacciNumsBetweenTwoLimits2(int startNo,int endNo) {
		if (startNo > endNo || endNo < 0) return;
		
		int n1=0,n2=1;
		for(;n1<=endNo;) {
			if(n1>=startNo) {
				System.out.print(n1+" ");
			}
			int n3=n1+n2;
			n1=n2;
			n2=n3;
		}
	}
	
	public static void main(String[] args) {
		printNFibonacciNumbers(10);
		
		System.out.println();
		System.out.println(nthFibonacciNum(10));
		
		printFibonacciUpToLimitN(1);
		System.out.println();
		
		
		System.out.println(isFibonacciNum(55));
		
		System.out.println(sumOfFirstNFibonacciNums(5));
		
		
		fibonacciNumsBetweenTwoLimits1(15,56);
		
		System.out.println();
		
		fibonacciNumsBetweenTwoLimits2(15,56);
	}

}
