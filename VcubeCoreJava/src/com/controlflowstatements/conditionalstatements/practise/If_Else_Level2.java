package com.controlflowstatements.conditionalstatements.practise;
/*
Level 2: Operators and Multiple Conditions (11–20)
11. Write a program to check whether a number is divisible by both 5 and 11.

12. Write a program to check whether a number is divisible by either 3 or 7.

13. Write a program to check whether a person is eligible for a driving license. The age must be at least 18 and the person must have a valid learner's license.

14. Write a program to check whether a given year is a leap year.

15. Write a program to find the largest of three numbers.

16. Write a program to find the smallest of three numbers.

17. Write a program to check whether a given character is an alphabet or a digit. Assume the input is a letter or digit.

18. Write a program to check whether a number lies within the range 100 to 500 (inclusive).

19. Write a program to check whether a number is outside the range 50 to 100.

20. Write a program to check whether a student is eligible for an examination. Attendance must be at least 75% and internal marks must be at least 20. */
public class If_Else_Level2 {

	public static void main(String[] args) {
		//11. Write a program to check whether a number is divisible by both 5 and 11.
		int n1=10;
		if(n1%5==0 && n1%11==0) {
			System.out.println("The number is divisible by both 5 and 11");
		}
		// 12. Write a program to check whether a number is divisible by either 3 or 7.
		int n2=10;
		if(n2%3==0 || n2%7==0) {
			System.out.println("The number is divisible by both 5 and 11");
		}
		
		//	13. Write a program to check whether a person is eligible for a driving license. 
		//	The age must be at least 18 and the person must have a valid learner's license.
		int age = 20;
		boolean hasLearnersLicense = true;
		if (age >= 18 && hasLearnersLicense) {
			System.out.println("Eligible for a driving license");
		} else {
			System.out.println("Not eligible for a driving license");
		}

		// 14. Check whether a given year is a leap year.
		int year = 2024;
		if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
			System.out.println(year + " is a leap year");
		} else {
			System.out.println(year + " is not a leap year");
		}

		// 15. Find the largest of three numbers.
		int a = 25, b = 42, c = 19;
		if (a >= b && a >= c) {
			System.out.println(a + " is the largest number");
		} else if (b >= a && b >= c) {
			System.out.println(b + " is the largest number");
		} else {
			System.out.println(c + " is the largest number");
		}

		// 16. Find the smallest of three numbers.
		int x = 25, y = 42, z = 19;
		if (x <= y && x <= z) {
			System.out.println(x + " is the smallest number");
		} else if (y <= x && y <= z) {
			System.out.println(y + " is the smallest number");
		} else {
			System.out.println(z + " is the smallest number");
		}

		// 17. Check whether a given character is an alphabet or a digit.
		// Assume the input is a letter or digit.
		char ch = '7';
		if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
			System.out.println(ch + " is an alphabet");
		} else {
			System.out.println(ch + " is a digit");
		}

		// 18. Check whether a number lies within the range 100 to 500 (inclusive).
		int num1 = 250;
		if (num1 >= 100 && num1 <= 500) {
			System.out.println(num1 + " lies within the range 100 to 500");
		} else {
			System.out.println(num1 + " does not lie within the range 100 to 500");
		}

		// 19. Check whether a number is outside the range 50 to 100.
		int num2 = 120;
		if (num2 < 50 || num2 > 100) {
			System.out.println(num2 + " is outside the range 50 to 100");
		} else {
			System.out.println(num2 + " is inside the range 50 to 100");
		}

		// 20. Check whether a student is eligible for an examination.
		// Attendance must be at least 75% and internal marks must be at least 20.
		double attendance = 80.5;
		int internalMarks = 22;
		if (attendance >= 75 && internalMarks >= 20) {
			System.out.println("Eligible for the examination");
		} else {
			System.out.println("Not eligible for the examination");
		}
		
		
	}

}
