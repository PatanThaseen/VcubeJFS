package com.controlflowstatements.conditionalstatements.practise;
/*31. Write a program to calculate a discount on a shopping bill. If the bill amount is ₹5,000 or more, give a 10% discount; otherwise, no discount.

32. Write a program to calculate electricity charges. If units consumed are 100 or less, charge ₹2 per unit; otherwise, charge ₹5 per unit for the entire consumption.

33. Write a program to check whether a customer is eligible for free delivery. The order amount must be at least ₹499 or the customer must have a premium membership.

34. Write a program to check whether a person can enter a movie rated 18+. The person's age must be at least 18.

35. Write a program to calculate an employee's bonus. If the employee has worked for at least 5 years, give a bonus of 10% of salary; otherwise, give no bonus.

36. Write a program to check whether a mobile battery needs charging. If the battery percentage is below 20%, display that charging is required.

37. Write a program to check whether a login attempt is successful. The entered username and password must both match the predefined credentials.

38. Write a program to check whether a withdrawal from a bank account is possible. The withdrawal amount must be positive and must not exceed the available balance.

39. Write a program to check whether a person is eligible for a senior citizen discount. The age must be 60 or above.

40. Write a program to calculate a cab fare. If the distance is 10 km or less, charge ₹100; otherwise, charge ₹15 per km for the entire distance.*/
public class If_Else_Level4 {

	public static void main(String[] args) {
//		31. Write a program to calculate a discount on a shopping bill. 
//		If the bill amount is ₹5,000 or more, give a 10% discount; otherwise, no discount.
		
		int bill=45000;
		double finalBill=0;
		double discount=(10.0/100)*bill;
		if(bill>=5000) {
			finalBill=bill-discount;
			System.out.println("Congrates!! you got 10% discount!! Hurrah 🤗");
		}
		else{
			finalBill=bill;
			System.out.println("No discount for shopping under 50000!!");
		}
		System.out.println("Final Bill is: "+finalBill);
		
//		32. Write a program to calculate electricity charges. If units consumed are 100 or less,
//		charge ₹2 per unit; otherwise, charge ₹5 per unit for the entire consumption.
		int units=450;
		int electricityBill;
		if(units>=0 && units<=100) {
			electricityBill=units*2;
		}
		else {
			electricityBill=units*5;
		}
		System.out.println("Electricity Bill is: "+electricityBill);
		
		
//		33. Write a program to check whether a customer is eligible for free delivery. 
//		The order amount must be at least ₹499 or the customer must have a premium membership.
		int orderAmount=600;
		boolean premiumMembership=true;
		if(orderAmount>=499 || premiumMembership) {
			System.out.println("Hey! customer u got free delevery!!!");
		}
		else {
			System.out.println("Order above 499 to get free delevery!!");
		}
//		34. Write a program to check whether a person can enter a movie rated 18+. The person's age must be at least 18.
		
		int age=16;
		if(age>=18) {
			System.out.println("Eligible to watch this movie");
		}
		else {
			System.out.println("Not eligible to watch!!! Go away");
		}
		
//		35. Write a program to calculate an employee's bonus. If the employee has worked for at least 5 years,
//		give a bonus of 10% of salary; otherwise, give no bonus.
		int empWorkingYears=4;
		double salary=60000;
		double bonus = 0;
		if(empWorkingYears>=5) {
			bonus=(10.0/100)*salary;
		}else {
			System.out.println("No bonus as lets hope next year u may get!!");
		}
		System.out.println("Bonus Amount: "+bonus);
		
//		36. Write a program to check whether a mobile battery needs charging. 
//		If the battery percentage is below 20%, display that charging is required.
		
		int bateryPercentage=10;
		if(bateryPercentage>=0 && bateryPercentage<20) {
			System.out.println("Charge the mobile!!");
		}
		
//		37. Write a program to check whether a login attempt is successful. 
//		The entered username and password must both match the predefined credentials.
		String userName="Thaseen";
		String password="Thaseen@1234";
		if(userName.equals("Thaseen Patan") && password.equals("Thaseen@3446")) {
			System.out.println("Logged in Successfully!!");
		}
		else {
			System.out.println("Invalid username or password!!");
		}
//		38. Write a program to check whether a withdrawal from a bank account is possible. 
//		The withdrawal amount must be positive and must not exceed the available balance.
		int amountToWithdraw=20000;
		int balance=60000000;
		if(amountToWithdraw>0 && amountToWithdraw<=balance) {
			System.out.println("Amount is Withdrawed Successfully!! ");
		}
		else {
			System.out.println("Enter positive amount or the amount is greater than the balance!!");
		}
		
		// 39. Write a program to check whether a person is eligible for a senior citizen discount.
		// The age must be 60 or above.
		int age1 = 65;

		if (age1 >= 60) {
		    System.out.println("Eligible for a senior citizen discount");
		} else {
		    System.out.println("Not eligible for a senior citizen discount");
		}

//		40. Write a program to calculate a cab fare. If the distance is 10 km or less, charge ₹100; 
//		otherwise, charge ₹15 per km for the entire distance.
		int distance=30;
		int fare=0;
		if(distance>0 && distance<=10) {
			fare=100;
			System.out.println("The cab fare is "+fare+ "Rupees");
		}
		else {
			fare=distance*15;
			System.out.println("The cab fare is "+fare+ "Rupees");
		}
		
		
	}

}
