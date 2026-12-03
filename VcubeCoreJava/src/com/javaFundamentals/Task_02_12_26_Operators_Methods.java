package com.javaFundamentals;
/*
1. Write a Java Program to complete below requirement
a) Declare a priceOfPencil = 7
b) a user has 100 rupees in his account he is trying to purchase the pencils 

c) calculate  how many pencils he can purchase with the amount he have and display the remaining balance
*/
public class Task_02_12_26_Operators_Methods {
	static int priceOfPencil = 7;
	int balance;
	public void info() {
		int purchased_pencils=this.balance/priceOfPencil;
		this.balance=(balance-purchased_pencils*priceOfPencil);
		System.out.println("Total Pencils the user can purchase: "+purchased_pencils);
		System.out.println("Remaining Balance: "+balance);
	}
	public static void main(String[] args) {
		Task_02_12_26_Operators_Methods user1=new Task_02_12_26_Operators_Methods();
		user1.balance=100;
		user1.info();
		

	}

}
