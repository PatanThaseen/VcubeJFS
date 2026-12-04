package com.javaFundamentals;
/* Question:
1. Write a Java Program to complete the below requirements:

a) Declare an integer literal representing the price of a mobile phone as "15000".

b) Declare a long literal representing a bank balance as "5000000000L".

c) Declare a float literal representing the GST percentage as "18.5F".

d) Declare a double literal representing the discount percentage as "12.5".

e) Calculate the GST amount and discount amount on the mobile phone price.

f) Calculate and display the final price after applying the discount and adding GST.

g) Display all the literal values and the final payable amount.
 */
public class Task_04_12_26_GSTCalculator {
	double gstCalc(int mobilePrice,float gstPercentage) {
		return (gstPercentage/100)*mobilePrice;
	}
	double discountCalc(int mobilePrice,double discountPercentage) {
		return (discountPercentage/100)*mobilePrice;
	}
	
	void main(String[] args) {
		int mobilePrice=15000;
		long bankBalance=5000000000L;
		float gstPercentage=18.5F;
		double discountPercentage=12.5;
		
		// calculating gst
		double gst_amount=gstCalc(mobilePrice,gstPercentage);
		// calculating discount
		double discount=discountCalc(mobilePrice, discountPercentage);
		
		double final_amount=mobilePrice;
		final_amount=final_amount+gst_amount-discount;
		
		
		System.out.println("Final Price: "+final_amount);
		

	}

}
