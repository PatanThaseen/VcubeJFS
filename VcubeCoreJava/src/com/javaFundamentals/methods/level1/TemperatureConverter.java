package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class TemperatureConverter {
	// Method 1: Celsius to Fahrenheit
    double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    // Method 2: Fahrenheit to Celsius
    double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }

	void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the choice \n 1. Celsius to Fahrenheit \n 2. Fahrenheit to Celsius");
		int choice=sc.nextInt();
		
		System.out.println("Enter the temperature value : ");
		double temp=sc.nextDouble();

		switch(choice) {
			case 1:
		        System.out.println("In Fahrenheit: " + celsiusToFahrenheit(temp));
		        break;
		    case 2:
		        System.out.println("In Celsius: " + fahrenheitToCelsius(temp));
		        break;
		    default:
		        System.out.println("Invalid choice!");
			
		}
	}


}
