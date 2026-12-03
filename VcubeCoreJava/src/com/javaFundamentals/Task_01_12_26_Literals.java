package com.javaFundamentals;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

/*1. Write a java program to calculate the largest number by using :

1. BigInteger , 2. BigDecimal 

Calculate the all operations like :
* Addition
* ⁠ Subtraction 
* Multiplication 
* Division 
*/
public class Task_01_12_26_Literals {

	public static void main(String[] args) {
		/// Big Integer
		BigInteger num1=new BigInteger("1234567");
		BigInteger num2=new BigInteger("123456789");
		
		System.out.println("Addition: "+num1.add(num2));

		System.out.println("Subtraction: "+num1.subtract(num2));

		System.out.println("Addition: "+num1.multiply(num2));

		System.out.println("Addition: "+num1.divide(num2));
		
		/// Big Decimal
		BigDecimal bd1 = new BigDecimal("1564564758.345678");
		BigDecimal bd2 = new BigDecimal("1557565645647.45678");
		
		System.out.println("Addition: "+bd1.add(bd2));

		System.out.println("Subtraction: "+bd1.subtract(bd2));

		System.out.println("multiplication: "+bd1.multiply(bd2));

		System.out.println("Division: "+bd1.divide(bd2,10,RoundingMode.HALF_UP));

		
	}

}
