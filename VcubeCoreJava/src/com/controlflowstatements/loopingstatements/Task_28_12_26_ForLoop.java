package com.controlflowstatements.loopingstatements;

import java.awt.DefaultFocusTraversalPolicy;
import java.util.Scanner;

/*1. Take a single alphabet character and check whether it is a vowel (a, e, i, o, u in both cases) or a consonant.

2. Take an amount in INR and a target currency code ("USD", "EUR", "GBP", "JPY"), then print the converted amount.
*/public class Task_28_12_26_ForLoop {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		// 1. Take a single alphabet character and check whether it is a vowel (a, e, i, o, u in both cases) or a consonant.

		char ch='h';
		if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'|| ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U') {
			System.out.println("The character is a vowel");
		}
		else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z')) {
			System.out.println("The character is a Consonent");
		}
		else {
			System.out.println("It is a special character!!");
		}
		
		// 2. Take an amount in INR and a target currency code ("USD", "EUR", "GBP", "JPY"), then print the converted amount.
		int amount=100;
		System.out.println("currency code \"USD\", \"EUR\", \"GBP\", \"JPY\"");
		System.out.println("Enter anyone of the above code");
		String choise=sc.next().toLowerCase();
		switch(choise) {
		case "usd"->{
			double usd=amount/83.50;
			System.out.println("Conversion of Indian rupee "+amount+" to USA Dollar is: "+usd);
		}
		case "eur"->{
			double eur=amount/90.20; // euro
			System.out.println("Conversion of Indian rupee "+amount+" to Europe currency is: "+eur);
		}
		case "gbp"->{
			double gbp=amount/105.80; //GBP stands for Great British pound
			System.out.println("Conversion of Indian rupee "+amount+" to Great British pound is: "+gbp);
		}
		case "jpy"->{
			double jpy=amount/0.55; //JPY stands for Japanese yen
			System.out.println("Conversion of Indian rupee "+amount+" to Japanese yen: "+jpy);
		}
		default ->{
			System.out.println("Enter valid currency code");
		}
		
		}
		
	}

}
