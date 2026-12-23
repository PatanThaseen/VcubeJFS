package com.controlflowstatements.conditionalstatements;
/*1. Calculate the total electricity bill based on units consumed:
      • First 50 units: ₹0.50/unit
      • Next 100 units (51–150): ₹0.75/unit
      • Next 100 units (151–250): ₹1.20/unit
      • Above 250 units: ₹1.50/unit

2. Check if a given year is a leap year using nested conditions:
• Divisible by 4 -> Check if divisible by 100 -> If yes, must also be divisible by 400.
*/public class Task_23_12_26_ElectricityBill_LeapYear {

	public static void main(String[] args) {
		
		// 1st answer
		int units=400;
		double bill=0;
		if(units<=50) {
			bill=units*0.50;
		}
		else if(units>50 && units<=150) {
			bill=(50*0.50)+((units-50)*0.75);
		}
		else if(units>150 && units<=250) {
			bill=(50*0.50)+(100*0.75)+((units-50-100)*1.20);
		}
		else{
			bill=(50*0.50)+(100*0.75)+(100*1.20)+((units-250)*1.50);
		}
		
		System.out.println("Electricity Bill is :"+bill);
		
		
		// 2nd answer
		int year=2020;
		if(year%4==0) {
			if(year%100==0) {
				if(year%400==0) {
					System.out.println("The given year is a leap year!!");
				}
				else {
					System.out.println("Given year is not a leap year!!");
				}
			}
			else {
				System.out.println("Given year is a leap year!!");
			}
		}
		else {
			System.out.println("Given year is not a leap year!!");
		}
	}

}
