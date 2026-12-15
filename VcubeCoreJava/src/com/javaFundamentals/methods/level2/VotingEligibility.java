package com.javaFundamentals.methods.level2;

import java.util.Scanner;

public class VotingEligibility {
	boolean voteEligibilityCheck(int age) {
		if(age>=18) {
			return true;
		}
		else {
			return false;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=sc.nextLine();
		System.out.println("Enter age:");
		int age=sc.nextInt();
		
		VotingEligibility obj1=new VotingEligibility();
		if(obj1.voteEligibilityCheck(age)) {
			System.out.println("Person named "+name+" is eligible to vote");
		}
		else {
			System.out.println("People with age 18 or greater are only eligible");
		}
		
		
		

	}

}
