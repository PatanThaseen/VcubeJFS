package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

/*ATM Transaction System
Create a basic ATM program.
Menu:
1. Check balance
2. Deposit
3. Withdraw
4. Change PIN
5. Exit
Requirements:
- Initial balance = ₹10,000.
- Deposit should increase balance.
- Withdrawal should not exceed available balance.
- Reject negative deposit or withdrawal amounts.
- Change PIN only when the old PIN is correct.
- After every transaction, display the updated balance where applicable.*/
public class SwitchCasePOC1 {
	static double balance=10000;
	static int pin=1223;
	static boolean isCardBlocked = false;
	static String continueChoice="y";
	public static boolean verifyPin(Scanner sc) {
		int attempts=0;
		int enteredPin;
		do {
			System.out.println("Enter your 4-Digit ATM pin!!");
			enteredPin=sc.nextInt();
			if(enteredPin==pin) {
				return true;
			}
			attempts++;
			if(attempts<3) System.out.println("Invalid pin!! Attempts left "+(3-attempts));
		}while(attempts<3);
		System.out.println("Your ATM Blocked for 24 hrs as you entered wrong ATM PIN more than 3 times");
		isCardBlocked=true;
		return false;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int choise;
		do {
			System.out.println("Welcome to ATM Transaction System!!");
			System.out.println("Choose your service!!");
			System.out.println("Choose 1 for checking balance");
			System.out.println("Choose 2 for deposit");
			System.out.println("Choose 3 for withdraw");
			System.out.println("Choose 4 for changing ATM pin");
			System.out.println("Choose 5 to exit");
			
			choise=sc.nextInt();
			
			switch(choise) {
			case 1->{
				if(verifyPin(sc)) {
					System.out.println("Your balance is: "+balance);
				}
			}
			case 2->{
				System.out.println("Enter the amount for deposit!!");
				double amt=sc.nextDouble();
				if(amt>0) {
					if(verifyPin(sc)) {
						balance+=amt;
						System.out.println("Deposit successful! Updated balance: ₹" + balance);
					}
				}
				else {
					System.out.println("Enter amount greaterthan 0");
				}	
			}
			case 3->{
				System.out.println("Enter the amount to withdraw!!");
				double amt=sc.nextDouble();
				if(amt>0 && amt<=balance) {
					if(verifyPin(sc)) {
						balance-=amt;
						System.out.println("Withdrawl successful! Updated balance: ₹" + balance);		
					}
				}
				else {
					System.out.println("Insufficient balance or enter amount greaterthan 0");
				}	
			}
			case 4->{
				if(verifyPin(sc)) {
					System.out.println("Enter the new pin");
					int newPin=sc.nextInt();
					
					pin=newPin;
					System.out.println("PIN changed successfully!");
				}
			}
			case 5-> System.out.println("Thank you for using the ATM. Have a nice day");
			default-> System.out.println("Invalid input! Please choose between 1 and 5.");
			}
			 // Stop the ATM session immediately if the card gets blocked
            if (isCardBlocked || choise==5) {
                break;
            }
            
            System.out.println("\nDo you want to continue? (y/n):");
            continueChoice = sc.next();
            if (!continueChoice.equalsIgnoreCase("y")) 
            	System.out.println("Thank you for using the ATM. Have a nice day");
            
			
		}while(continueChoice.equalsIgnoreCase("y"));
		
		
		
		
	}

}
