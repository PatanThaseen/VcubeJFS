package com.controlflowstatements.conditionalstatements.practise;
/*41. Write a program to check whether a given integer is within the range -100 to 100, including both boundaries.

42. Write a program to check whether a number is divisible by 2 and 3 but not divisible by 5.

43. Write a program to check whether a given number is a valid three-digit number, including negative three-digit numbers.

44. Write a program to check whether a given month number (1–12) belongs to the first half or second half of the year. Reject invalid month numbers.

45. Write a program to check whether a given day number (1–7) represents a weekday or weekend. Assume 1 = Monday and 7 = Sunday. Reject invalid inputs.

46. Write a program to check whether a given time (in 24-hour format) is valid. Hours must be between 0 and 23 and minutes between 0 and 59.

47. Write a program to check whether a given number is a four-digit number whose first digit and last digit are equal.

48. Write a program to check whether a given point (x, y) lies inside or on the boundary of a square centered at the origin with side length 10.

49. Write a program to check whether a student is eligible for admission. Mathematics marks must be at least 60, Physics marks at least 50, Chemistry marks at least 50, and the total of all three subjects must be at least 180.

50. Write a program to check whether a given date is valid. Accept day, month, and year as inputs. Consider leap years and the different number of days in each month.
*/public class If_Else_Level5 {

	public static void main(String[] args) {
//		41. Write a program to check whether a given integer is within the range -100 to 100, including both boundaries.
		int n=23;
		if(n>=-100 && n<=100) {
			System.out.println("Yes the integer is within the range -100 to 100");
		}
		else {
			System.out.println("The integer is out of the range!!!");
		}
		
//		42. Write a program to check whether a number is divisible by 2 and 3 but not divisible by 5.
		int n2=12;
		if(n2%2==0 && n2%3==0 && n2%5!=0) {
			System.out.println("Yes the given number is divisible by 2 and 3 but not divisible by 5");
		}
		else {
			System.out.println("doesnt meet the required condition!!");
		}
//		43. Write a program to check whether a given number is a valid three-digit number, 
//		including negative three-digit numbers.
		int num = -456;

		if ((num >= 100 && num <= 999) || (num >= -999 && num <= -100)) {
		    System.out.println(num + " is a valid three-digit number");
		} else {
		    System.out.println(num + " is not a valid three-digit number");
		}
		
//		44. Write a program to check whether a given month number (1–12) 
//		belongs to the first half or second half of the year. Reject invalid month numbers.
		int monthNo=4;
		if(monthNo>=1 && monthNo<=12) {			
			if(monthNo>=1 && monthNo<=6) {
				System.out.println("Month no belongs to 1st half");
			}
			else {
				System.out.println("Month no belongs to 2nd half");
			}
		}else {
			System.out.println("Enter a valid month number!!");
		}
//		45. Write a program to check whether a given day number (1–7) represents a weekday or weekend. 
//		Assume 1 = Monday and 7 = Sunday. Reject invalid inputs.
		int dayNo=1;
		if(dayNo>=1 && dayNo<=7) {
			if(dayNo>=1 && dayNo<=5) {
				System.out.println("This is a weekday!!");
			}
			else {
				System.out.println("This is a weekend!!");
			}
		}
		else {
			System.out.println("The days of a week are between 1-7, so enter valid day number!!");
		}
		
//		46. Check whether a given time (in 24-hour format) is valid.
// 		Hours must be between 0 and 23 and minutes between 0 and 59.
		int hours = 14;
		int minutes = 45;
		if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
			System.out.println("Valid 24-hour time");
		} else {
			System.out.println("Invalid 24-hour time");
		}

//		47. Check whether a given number is a four-digit number whose first digit and last digit are equal.
		int num1 = -4124;
		int absNum = Math.abs(num1);
		if (absNum >= 1000 && absNum <= 9999) {
			int firstDigit = absNum / 1000;
			int lastDigit = absNum % 10;
			if (firstDigit == lastDigit) {
				System.out.println(num + " is a 4-digit number with equal first and last digits");
			} else {
				System.out.println(num + " is a 4-digit number, but first and last digits differ");
			}
		} else {
			System.out.println(num + " is not a valid four-digit number");
		}	
		
//		48. Write a program to check whether a given point (x, y) lies inside or on the boundary of a square centered at the origin with side length 10.

//		49. Write a program to check whether a student is eligible for admission. Mathematics marks must be at least 60, Physics marks at least 50, Chemistry marks at least 50, and the total of all three subjects must be at least 180.

//		50. Write a program to check whether a given date is valid. Accept day, month, and year as inputs. Consider leap years and the different number of days in each month.

	}

}
