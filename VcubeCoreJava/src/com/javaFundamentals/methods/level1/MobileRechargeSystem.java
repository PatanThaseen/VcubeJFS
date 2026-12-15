package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class MobileRechargeSystem {

	void checkBalance(double remainingBalance) {
		System.out.println("Remaining Wallet Balance: " + remainingBalance);
	}

	void recharge(String name, long mobileNumber, double walletBalance, double rechargeAmount) {
		System.out.println();
		System.out.println("Customer Name: " + name);
		System.out.println("Mobile Number: " + mobileNumber);
		System.out.println("Wallet Balance: " + walletBalance);

		if (rechargeAmount <= 0) {
			System.out.println();
			System.out.println("Invalid Recharge Amount!");
		} else if (walletBalance >= rechargeAmount) {
			double remainingBalance = walletBalance - rechargeAmount;
			System.out.println();
			System.out.println("Recharge Successful!");
			System.out.println();
			checkBalance(remainingBalance);
		} else {
			System.out.println();
			System.out.println("Insufficient Balance!");
			checkBalance(walletBalance);
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter Customer Name: ");
		String name = sc.nextLine();

		System.out.print("Enter Mobile Number: ");
		long mobileNumber = sc.nextLong();

		System.out.print("Enter Wallet Balance: ");
		double walletBalance = sc.nextDouble();

		System.out.print("Enter recharge amount: ");
		double rechargeAmount = sc.nextDouble();

		MobileRechargeSystem user1 = new MobileRechargeSystem();
		user1.recharge(name, mobileNumber, walletBalance, rechargeAmount);

		sc.close();
	}
}
