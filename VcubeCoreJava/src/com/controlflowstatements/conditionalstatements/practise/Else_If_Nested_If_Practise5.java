package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class Else_If_Nested_If_Practise5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q41: Write a Java program to check whether a given number lies within the range -100 to 100 (including both limits).
        int num41 = sc.nextInt();

        if (num41 >= -100 && num41 <= 100)
            System.out.println("Number is within the range");
        else
            System.out.println("Number is outside the range");


        // Q42: Write a Java program to check whether a number is divisible by both 2 and 3, but not divisible by 5.
        int num42 = sc.nextInt();

        if (num42 % 2 == 0 && num42 % 3 == 0 && num42 % 5 != 0)
            System.out.println("Valid number");
        else
            System.out.println("Invalid number");


        // Q43: Write a Java program to check whether a given number is a three-digit number, including negative three-digit numbers.
        int num43 = sc.nextInt();

        if (num43 >= 100 && num43 <= 999 || num43 >= -999 && num43 <= -100)
            System.out.println("Three-digit number");
        else
            System.out.println("Not a three-digit number");


        // Q44: Write a Java program to read a month number and check whether it belongs to the first half (1–6) or second half (7–12) of the year. Display an invalid message for other values.
        int month44 = sc.nextInt();

        if (month44 >= 1 && month44 <= 6)
            System.out.println("First half of the year");
        else if (month44 >= 7 && month44 <= 12)
            System.out.println("Second half of the year");
        else
            System.out.println("Invalid month");


        // Q45: Write a Java program to read a day number (Monday = 1, Sunday = 7) and check whether it is a weekday or weekend. Reject invalid day numbers.
        int day45 = sc.nextInt();

        if (day45 >= 1 && day45 <= 5)
            System.out.println("Weekday");
        else if (day45 == 6 || day45 == 7)
            System.out.println("Weekend");
        else
            System.out.println("Invalid day number");


        // Q46: Write a Java program to check whether the given time is valid in 24-hour format. Hours must be between 0 and 23, and minutes must be between 0 and 59.
        int hours46 = sc.nextInt();
        int minutes46 = sc.nextInt();

        if (hours46 >= 0 && hours46 <= 23 && minutes46 >= 0 && minutes46 <= 59)
            System.out.println("Valid time");
        else
            System.out.println("Invalid time");


        // Q47: Write a Java program to check whether a positive four-digit number has the same first and last digits.
        int num47 = sc.nextInt();

        if (num47 >= 1000 && num47 <= 9999) {
            int firstDigit47 = num47 / 1000;
            int lastDigit47 = num47 % 10;

            if (firstDigit47 == lastDigit47)
                System.out.println("First and last digits are equal");
            else
                System.out.println("First and last digits are not equal");
        } else
            System.out.println("Not a positive four-digit number");


        // Q48: Write a Java program to check whether a point (x, y) lies inside or on the boundary of a square centred at the origin with side length 10. The coordinates must be between -5 and 5.
        int x48 = sc.nextInt();
        int y48 = sc.nextInt();

        if (x48 >= -5 && x48 <= 5 && y48 >= -5 && y48 <= 5)
            System.out.println("Point is inside or on the square boundary");
        else
            System.out.println("Point is outside the square");


        // Q49: Write a Java program to check admission eligibility. A student must score at least 60 in Mathematics, 50 in Physics, 50 in Chemistry, and a total of at least 180 marks.
        int maths49 = sc.nextInt();
        int physics49 = sc.nextInt();
        int chemistry49 = sc.nextInt();

        int total49 = maths49 + physics49 + chemistry49;

        if (maths49 >= 60 && physics49 >= 50 && chemistry49 >= 50 && total49 >= 180)
            System.out.println("Eligible for admission");
        else
            System.out.println("Not eligible for admission");


        // Q50: Write a Java program to check whether a given date is valid by considering the number of days in each month and leap-year rules.
        int day50 = sc.nextInt();
        int month50 = sc.nextInt();
        int year50 = sc.nextInt();

        int maxDays50 = 0;

        if (year50 > 0) {
            if (month50 == 1 || month50 == 3 || month50 == 5 || month50 == 7 ||
                month50 == 8 || month50 == 10 || month50 == 12)
                maxDays50 = 31;
            else if (month50 == 4 || month50 == 6 || month50 == 9 || month50 == 11)
                maxDays50 = 30;
            else if (month50 == 2) {
                if (year50 % 400 == 0 || (year50 % 4 == 0 && year50 % 100 != 0))
                    maxDays50 = 29;
                else
                    maxDays50 = 28;
            }

            if (day50 >= 1 && day50 <= maxDays50 && maxDays50 != 0)
                System.out.println("Valid date");
            else
                System.out.println("Invalid date");
        } else
            System.out.println("Invalid year");

    }
}