package com.controlflowstatements.conditionalstatements.practise;

/*Level 3: Logical Thinking and Conditions (21–30)
21. Write a program to check whether a given number is a two-digit number or not. Consider negative two-digit numbers too.

22. Write a program to check whether the last digit of a number is 5 or not.

23. Write a program to check whether a three-digit number has all three digits equal.

24. Write a program to check whether a given number is a three-digit palindrome.

25. Write a program to check whether a person is eligible for a bank loan. Conditions: age must be at least 21, monthly salary must be at least ₹25,000, and credit score must be at least 700.

26. Write a program to check whether a triangle is valid using its three sides. The sum of any two sides must be greater than the third side.

27. Write a program to check whether a triangle is equilateral or not.

28. Write a program to check whether a given character is a special character (neither an alphabet nor a digit).

29. Write a program to check whether a number is a multiple of 10 but not a multiple of 20.

30. Write a program to check whether a student qualifies for a scholarship. The student must score at least 90% and family annual income must be below ₹3,00,000.*/
public class If_Else_Level3 {

	public static void main(String[] args) {
//		21. Write a program to check whether a given number is a two-digit number or not. Consider negative two-digit numbers too.
		int n1=12;
		if((n1>=10 && n1<=99 ) || (n1>=-99 && n1<=-10)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
//		22. Write a program to check whether the last digit of a number is 5 or not.
		int n2=15;
		if(Math.abs(n2)%10==5) {
			System.out.println("last digit of a number is 5");
		}
		else {
			System.out.println("last digit of a number is not 5");
		}

//		23. Write a program to check whether a three-digit number has all three digits equal.
		int n=222;
		if((n>=100 && n<=999) || (n>=-999 && n<=-100)) {
			int dig1=n%10;
			n=n/10;
			int dig2=n%10;
			n=n/10;
			int dig3=n%10;
			
			if(dig1==dig2 && dig2==dig3) {
				System.out.println("The given three-digit number has all three digits equal");
			}
			else {
				System.out.println("The given three-digit number has three diffrent digits");				
			}
			
		}
		else {
			System.out.println("Enter a valid 3 digit number");
			
		}

//		24. Write a program to check whether a given number is a three-digit palindrome.
		int n3=999;
		n3=Math.abs(n3);
		
		if(n3>=100 && n3<=999) {
			int lastDig=n3%10;
			n3=n3/10;
			n3=n3/10;
			int firstDig=n3%10;
			
			if(lastDig==firstDig) {
				System.out.println("The given number is a three-digit palindrome");
			}
			else {
				System.out.println("The given number is not a three-digit palindrome");
			}
		}
		else {
			System.out.println("Enter valid 3dig number");
			
		}
//		25. Write a program to check whether a person is eligible for a bank loan. 
//		Conditions: age must be at least 21, monthly salary must be at least ₹25,000, and credit score must be at least 700.
		int age=34;
		double sal=50000;
		int creditScore=900;
		
		if(age>=21 && sal>=25000 && creditScore>=700) {
			System.out.println("Person is eligible for a bank loan");
		}else {
			System.out.println("Person is not eligible for a bank loan");
		}
		
//		26. Write a program to check whether a triangle is valid using its three sides. 
//		The sum of any two sides must be greater than the third side.
		
		int side1=3;
		int side2=4;
		int side3=2;
		
		if(side1 > 0 && side2 > 0 && side3 > 0 &&
			    (side1 + side2 > side3) && (side2 + side3 > side1) && (side3 + side1 > side2) ) {
			System.out.println("Yes the triangle is valid using its three sides");
		}else {
			System.out.println("not valid");
			
		}
		
//		27. Write a program to check whether a triangle is equilateral or not.

		int s1=2;
		int s2=2;
		int s3=2;
		if (s1 > 0 && s1 == s2 && s2 == s3) {
		    System.out.println("Yes, the given triangle is equilateral");
		} else {
		    System.out.println("No, the given triangle is not equilateral");
		}

		
//		28. Write a program to check whether a given character is a special character (neither an alphabet nor a digit).
		char ch='a';
		if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z') || (ch>='0' && ch<='9')) {
			System.out.println(false);
		}else {
			System.out.println(true);
		}
		
//		29. Write a program to check whether a number is a multiple of 10 but not a multiple of 20.
		int n4=4;
		if(n4%10==0 && n4%20!=0) {
			System.out.println("Yes, The given number is a multiple of 10 but not a multiple of 20");
		}
		else {
			System.out.println("No, The given number is a multiple of 10 but not a multiple of 20");
			
		}
		
//		30. Write a program to check whether a student qualifies for a scholarship. 
//		The student must score at least 90% and family annual income must be below ₹3,00,000.*/
	
		int stuPer=95;
		double annualIncome=2540000;
		
		if(stuPer>=90 && annualIncome<300000) {
			System.out.println("Congrates!! student qualifies for a scholarship");
		}else {
			System.out.println("Better luck next time");
		}
		
			
	}

}
