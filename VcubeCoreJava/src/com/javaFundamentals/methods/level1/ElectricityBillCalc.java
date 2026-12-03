package com.javaFundamentals.methods.level1;
//2. Electricity Bill Calculator	calculateBill(), displayBill()
public class ElectricityBillCalc {
	// Calculating bill
	int calculateBill(int units) {
		int bill=0;
		if(units<=100) {
			bill = units * 2;
		}
		else if(units<=200) {
			bill=(100*2)+((units-100)*3);
		}
		else {
			bill=(100*2)+(100*3)+((units-200)*5);
		}
		return bill;
	}		
		void displayBill(String customerName, int customerId, int units) {
	        if (units < 0) {
	            System.out.println("Invalid input! Units consumed cannot be negative.");
	            return; 
	         }
	        
	        double totalBill = calculateBill(units);

	        System.out.println("\n--- Electricity Bill ---");
	        System.out.println("Customer Name : " + customerName);
	        System.out.println("Customer ID   : " + customerId);
	        System.out.println("Units Consumed: " + units);
	        System.out.println("Total Bill    : ₹" + totalBill);
	}
	public static void main(String[] args) {
		String customerName="Thaseen";
		int id=12220;
		int units=-1;
		
		ElectricityBillCalc calculator = new ElectricityBillCalc();
        calculator.displayBill(customerName, id, units);

        
	}

}
