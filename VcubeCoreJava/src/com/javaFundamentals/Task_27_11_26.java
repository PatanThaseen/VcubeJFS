package com.javaFundamentals;
/* 1. Write a Java program named BillingSystem that simulates a retail checkout process

1. Declare :
* byte itemCount
* double itemPrice
* int discount
* char grade

1. Widening Casting: Store discount (int) into a double variable exactDiscount.

2. Calculate finalBill after applying the discount (subtotal - (subtotal * exactDiscount / 100)).

3. Narrowing Casting: Convert finalBill (double) into an int variable roundedBill.

4. Convert grade (char) into its ASCII int value gradeCode.

5. Print finalBill, roundedBill, and gradeCode
*/
public class Task_27_11_26 {
	
	public static void main(String[] args) {
		byte itemCount=4;
		double itemPrice=200;
		int discount=10;
		char grade='A';
		
		
//		1. Widening Casting: Store discount (int) into a double variable exactDiscount.
		double dDiscount=(double)discount;
		
//		2. Calculate finalBill after applying the discount (subtotal - (subtotal * exactDiscount / 100)).
		double finalBill=(itemPrice-(itemPrice*discount/100));
		
//		3. Narrowing Casting: Convert finalBill (double) into an int variable roundedBill.
		int roundedBill=(int)finalBill;
		
//		4. Convert grade (char) into its ASCII int value gradeCode.
		int gradeCode=grade;
		
//		5. Print finalBill, roundedBill, and gradeCode
		System.out.println("The Final Bill is: "+finalBill);
		System.out.println("The Rounded Bill is: "+roundedBill);
		System.out.println("The Grade Code is: "+gradeCode);
		
		
	}
}
