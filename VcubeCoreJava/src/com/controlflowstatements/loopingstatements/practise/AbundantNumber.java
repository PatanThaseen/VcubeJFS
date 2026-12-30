package com.controlflowstatements.loopingstatements.practise;
/*
 * A number is abundant when the sum of its proper divisors is greater than the
 * original number.
 * 
 * Example:
 * 
 * Input: 12
 * 
 * Proper divisors: 1, 2, 3, 4, 6
 * 
 * Sum = 16
 * 
 * Since 16 > 12, output is true.
 */


public class AbundantNumber {
	static boolean isAbundantNumber(int n) {
		boolean isAbundant=false;
		int sumOffactors=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sumOffactors=sumOffactors+i;
			}
		}
		if(sumOffactors>n) isAbundant=true;
		return isAbundant;
	}
	public static void main(String[] args) {
		System.out.println("Is the number Harshard: "+isAbundantNumber(12));
		
	}

}
