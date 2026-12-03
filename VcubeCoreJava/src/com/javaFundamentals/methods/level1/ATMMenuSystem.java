package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class ATMMenuSystem {

    // 1. current balance Display method
    void checkBalance(double balance) {
        System.out.println("Current Balance: " + balance);
    }

    // 2. deposite method
    double deposit(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount! Please enter a positive value.");
            return balance;
        }
        balance += amount;
        System.out.println("Amount deposited successfully!");
        checkBalance(balance);
        return balance;
    }

    // 3. Withdraw method
    double withdraw(double balance, double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount! Please enter a positive value.");
        } else if (amount > balance) {
            System.out.println("\nInsufficient balance! Withdrawal failed.");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn successfully!");
            checkBalance(balance);
        }
        return balance;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATMMenuSystem atm = new ATMMenuSystem();

        double balance = 10000; 
        int choice;

        System.out.println("Welcome to Vcube Bank!");

        while (true) {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    atm.checkBalance(balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    
                    balance = atm.deposit(balance, depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    
                    balance = atm.withdraw(balance, withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for banking with Vcube Bank.");
                    sc.close();
                    return; 

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }
        }
    }
}
