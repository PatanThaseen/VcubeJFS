package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;
/*Requirements:
 1. Advanced Banking Fraud Detection & Transaction Authorization
Implement only these requirements:
1. Assume the account status is stored internally as Active, Frozen or Blocked.
2. Assume the account balance is ₹80,000.
3. Assume the daily transaction limit is ₹1,00,000.
4. Take the transaction amount from the customer.
5. Validate whether the entered amount is positive.
6. Check account status.
7. If the account is active, check whether sufficient balance exists.
8. If sufficient balance exists, check whether the transaction is within the daily limit.
9. Display the appropriate result.*/
public class POC1 {
	static String accountStatus="Active";
	static double balance=1500000;
	static double transctionLimit=100000;
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount for transction!!");
		double amount=sc.nextDouble();
		if(amount>0) {
			if(accountStatus=="Active") {
				System.out.println("Your account is active.. Checking balance to validate the transction");
				System.out.println("Your Current balance is:"+balance);
				if(amount<=balance && amount<=transctionLimit) {
					balance-=amount;
					System.out.println("The transcation of "+amount+" is successful");
					System.out.println("The available balance is :"+balance);
				}
			}
			
		}else {
			System.out.println("Amount should be positive!!");
		}
	}

}
