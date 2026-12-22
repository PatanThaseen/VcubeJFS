package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class Else_If_Nested_If_Practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q11: Write a Java program to read an integer and check whether it is divisible by both 5 and 11.
        int num11 = sc.nextInt();

        if (num11 % 5 == 0 && num11 % 11 == 0)
            System.out.println("Divisible by both 5 and 11");
        else
            System.out.println("Not divisible by both 5 and 11");


        // Q12: Write a Java program to read an integer and check whether it is divisible by either 3 or 7. Divisibility by at least one of them is sufficient.
        int num12 = sc.nextInt();

        if (num12 % 3 == 0 || num12 % 7 == 0)
            System.out.println("Divisible by 3 or 7");
        else
            System.out.println("Not divisible by 3 or 7");


        // Q13: Write a Java program to check driving licence eligibility. A person must be at least 18 years old and must have a valid learner's licence.
        int age13 = sc.nextInt();
        boolean learnerLicense13 = sc.nextBoolean();

        if (age13 >= 18 && learnerLicense13)
            System.out.println("Eligible for driving licence");
        else
            System.out.println("Not eligible for driving licence");


        // Q14: Write a Java program to read a year and determine whether it is a leap year. A year is a leap year if it is divisible by 400, or divisible by 4 but not by 100.
        int year14 = sc.nextInt();

        if (year14 % 400 == 0 || (year14 % 4 == 0 && year14 % 100 != 0))
            System.out.println("Leap year");
        else
            System.out.println("Not a leap year");


        // Q15: Write a Java program to read three integers and display the largest among them. Handle cases where two or more values are equal.
        int a15 = sc.nextInt();
        int b15 = sc.nextInt();
        int c15 = sc.nextInt();

        if (a15 >= b15 && a15 >= c15)
            System.out.println("Largest: " + a15);
        else if (b15 >= a15 && b15 >= c15)
            System.out.println("Largest: " + b15);
        else
            System.out.println("Largest: " + c15);


        // Q16: Write a Java program to read three integers and display the smallest among them. Handle cases where two or more values are equal.
        int a16 = sc.nextInt();
        int b16 = sc.nextInt();
        int c16 = sc.nextInt();

        if (a16 <= b16 && a16 <= c16)
            System.out.println("Smallest: " + a16);
        else if (b16 <= a16 && b16 <= c16)
            System.out.println("Smallest: " + b16);
        else
            System.out.println("Smallest: " + c16);


        // Q17: Write a Java program to read a character and identify whether it is an English alphabet, a numeric digit, or neither.
        char ch17 = sc.next().charAt(0);

        if ((ch17 >= 'A' && ch17 <= 'Z') || (ch17 >= 'a' && ch17 <= 'z'))
            System.out.println("Alphabet");
        else if (ch17 >= '0' && ch17 <= '9')
            System.out.println("Digit");
        else
            System.out.println("Neither alphabet nor digit");


        // Q18: Write a Java program to read an integer and check whether it lies within the inclusive range 100 to 500.
        int num18 = sc.nextInt();

        if (num18 >= 100 && num18 <= 500)
            System.out.println("Within range");
        else
            System.out.println("Outside range");


        // Q19: Write a Java program to read an integer and check whether it lies outside the range 50 to 100. Treat both 50 and 100 as being inside the range.
        int num19 = sc.nextInt();

        if (num19 < 50 || num19 > 100)
            System.out.println("Outside range");
        else
            System.out.println("Within range");


        // Q20: Write a Java program to check exam eligibility using attendance percentage and internal marks. A student is eligible only if attendance is at least 75% and internal marks are at least 20.
        double attendance20 = sc.nextDouble();
        int internalMarks20 = sc.nextInt();

        if (attendance20 >= 75 && internalMarks20 >= 20)
            System.out.println("Eligible for exam");
        else
            System.out.println("Not eligible for exam");
    }
}
