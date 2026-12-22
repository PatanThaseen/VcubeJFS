package com.controlflowstatements.conditionalstatements;

import java.util.Scanner;

/*1. Take a person's age as input. Print if they are eligible to vote (18+). If they are 60 or older, 
  	 also print that they qualify for senior citizen benefits.

2. Student Grading System: Take marks (0–100) as input and assign a grade:
        • 90–100: Grade A
        • 80–89: Grade B
        • 70–79: Grade C
        • 60–69: Grade D
        • Below 60: Fail
        • Also handle invalid input
          (less than 0 or greater than 100).
*/public class Task_22_12_26_Else_If {

	public static void main(String[] args) {
		//1st ans
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("Yes you are eligible to vote!!");
			if(age>=60) {
				System.out.println("As your age is 60 or above you are also qualified for senior citizen benefits.Hurrah!! ");
			}
		}else {
			System.out.println("Not eligible to vote minimum age to vote is 18 or above");
		}
		
		
		//2nd ans
		System.out.println("Enter your percentage: ");
		int percentage=sc.nextInt();
		if(percentage<0 && percentage>100) {
			System.out.println("Please enter valid percentage!!");
		}
		else if(percentage>=90 && percentage<=100) {
			System.out.println("Grade A");
		}else if(percentage>=80 && percentage<=89) {
			System.out.println("Grade B");
		}else if(percentage>=70 && percentage<=79) {
			System.out.println("Grade C");
		}else if(percentage>=60 && percentage<=69) {
			System.out.println("Grade D");
		}else{
			System.out.println("Failed!! Work Hard");
		}
		
	}

}
