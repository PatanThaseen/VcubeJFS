package com.javaFundamentals;
/*
Java (Operators):

1. Write a Java program to calculate the total and average marks of a student in three subjects using arithmetic operators.

2. Declare "a = 25, b = 15, c = 10". Using relational and logical operators, check whether "a > b" and "b > c". Display the boolean result 

3. Evaluate the following expression and display the final values. Reassign new values and repeat.

I/P:

int a = 10, b = 5, c = 3;

int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++;  
*/
public class Task_18_12_26_Operators3 {

	public static void main(String[] args) {
		// 1st ques answer
		int marks1=99;
		int marks2=95;
		int marks3=96;
		
		int totalMarks=marks1+marks2+marks3;
		
		double avgMarks=(totalMarks/3);
		
		System.out.println(totalMarks);
		System.out.println(avgMarks);
		
		//2nd ques answer
//		int a = 25;
//		int b = 15;
//		int c = 10;
//		
//		System.out.println((a>b && b>c));
		
		//3rd ques answer
		int a = 10;
		int b = 5;
		int c = 3;

		int d = a++ + ++b * c-- - --a + b++ * ++c - a-- + --b * c++; 
		System.out.println(d);
		
		
		
	}

}
