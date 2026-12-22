package com.controlflowstatements.conditionalstatements.practise;
/*
1. Write a Java program to check whether a number is positive or negative. Consider zero separately using the allowed conditional structure.

2. Write a program to check whether a number is even or odd.

3. Write a program to check whether a person is eligible to vote. The minimum voting age is 18.

4. Write a program to check whether a student has passed or failed. Passing marks are 35 or above.

5. Write a program to find the greater of two numbers.

6. Write a program to find the smaller of two numbers.

7. Write a program to check whether two given numbers are equal or different.

8. Write a program to check whether a given character is an uppercase letter or not.

9. Write a program to check whether a given character is a vowel or consonant.

10. Write a program to check whether a number is divisible by 5 or not.*/

public class If_Else_Level1 {

	public static void main(String[] args) {
		// 1.done in lab
		// 2.done in lab
		// 3.Write a program to check whether a person is eligible to vote. The minimum
		// voting age is 18.
		int age = 21;
		if (age > 18) {
			System.out.println("Eligible to vote");
		} else {
			System.out.println("Not eligible to vote");
		}

		// 4.Write a program to check whether a student has passed or failed. Passing
		// marks are 35 or above.
		int marks = 21;
		if (marks >= 35) {
			System.out.println("Passed");
		} else {
			System.out.println("Failed");
		}

		// 5.Write a program to find the greater of two numbers.
		int a = 10;
		int b = 20;
		if (a > b) {
			System.out.println("A is greater");
		} else {
			System.out.println("B is greater");
		}

		// 6. Write a program to find the smaller of two numbers.
		int a2 = 10;
		int b2 = 20;
		if (b2 > a2) {
			System.out.println("B is greater");
		} else {
			System.out.println("A is greater");
		}

		// 7. Write a program to check whether two given numbers are equal or different.

		int n1 = 10;
		int n2 = 20;
		if (n1 == n2)
			System.out.println("Given numbers are equal");
		else
			System.out.println("Given numbers are not equal");

		// 8. Check whether a given character is an uppercase letter or not.
		char ch1 = 'G';
		if (ch1 >= 'A' && ch1 <= 'Z') {
			System.out.println(ch1 + " is an uppercase letter");
		} else {
			System.out.println(ch1 + " is not an uppercase letter");
		}

		// 9. Check whether a given character is a vowel or consonant.
		char ch2 = 'e';
		if ((ch2 >= 'a' && ch2 <= 'z') || (ch2 >= 'A' && ch2 <= 'Z')) {
			if (ch2 == 'a' || ch2 == 'e' || ch2 == 'i' || ch2 == 'o' || ch2 == 'u' || ch2 == 'A' || ch2 == 'E'
					|| ch2 == 'I' || ch2 == 'O' || ch2 == 'U') {
				System.out.println(ch2 + " is a vowel");
			} else {
				System.out.println(ch2 + " is a consonant");
			}
		} else {
			System.out.println(ch2 + " is not an alphabet");
		}

		// 10. Check whether a number is divisible by 5 or not.
		int num = 35;
		if (num % 5 == 0) {
			System.out.println(num + " is divisible by 5");
		} else {
			System.out.println(num + " is not divisible by 5");
		}

	}

}
