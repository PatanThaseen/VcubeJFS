package com.javaFundamentals.methods.level2;

import java.util.Scanner;

public class DiscountCalculator {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the product name: ");
		String pName = sc.nextLine();
		
		System.out.println("Enter the product price: ");
		double pPrice = sc.nextDouble();
		
		double discountPer = 12.5;
		
		// Calculate discount and final price
		double discountAmount = getDiscountAmount(pPrice, discountPer);
		double finalPrice = getFinalPrice(pPrice, discountAmount);
		
		// Display the results
		System.out.println("--- Bill Summary ---");
		System.out.println("Product: " + pName);
		System.out.printf("Original Price: %.2f\n", pPrice);
		System.out.printf("Discount (%.1f%%): %.2f\n", discountPer, discountAmount);
		System.out.printf("Final Price: %.2f\n", finalPrice);
		
		sc.close();
	}

	// Method to calculate and return the discount amount
	public static double getDiscountAmount(double price, double discountPercentage) {
		return (price * discountPercentage) / 100.0;
	}

	// Method to calculate and return the final price after discount
	public static double getFinalPrice(double price, double discountAmount) {
		return price - discountAmount;
	}
}
