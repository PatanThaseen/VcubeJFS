package com.javaFundamentals.methods.level2;

import java.util.Scanner;

public class LoanEligibilityChecker {
	boolean checkEligibility(double sal, double loanCommit) {
		if (sal >= 25000 && loanCommit < ((40.0 / 100) * sal)) {
			return true;
		}
		return false;
	}

	public static double calculateEMI(double loanAmount, double annualInterestRate, int loanTenureYears) {
		double r = annualInterestRate / 12 / 100;
		int n = loanTenureYears * 12;

		if (r == 0) {
			return loanAmount / n;
		}

		double powerTerm = Math.pow(1 + r, n);
		return (loanAmount * r * powerTerm) / (powerTerm - 1);
	}

	void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Customer name: ");
		String name = sc.nextLine();

		System.out.println("Enter Customer monthly salary: ");
		double sal = sc.nextDouble();

		System.out.println("Enter Customer's Existing monthly loan commitments: ");
		double loanCommit = sc.nextDouble();

		System.out.println("Enter Customer's requested loan amount: ");
		double loanAmount = sc.nextDouble();

		System.out.print("Enter annual interest rate (%): ");
		double annualInterestRate = sc.nextDouble();

		System.out.print("Enter loan tenure in years: ");
		int loanTenureYears = sc.nextInt();
		
		
		System.out.println("\n--- Loan Assessment for " + name + " ---");
		boolean isEligible = checkEligibility(sal, loanCommit);
		if (isEligible) {
			double emi = calculateEMI(loanAmount, annualInterestRate, loanTenureYears);
			System.out.println("Status: ELIGIBLE");
			System.out.printf("Calculated Monthly EMI: %.2f\n", emi);
		} else {
			System.out.println("Status: NOT ELIGIBLE");
			System.out.println("Reason: Salary must be >= 25,000 and existing commitments must be < 40% of salary.");
		}
		
		
		

	}

}
