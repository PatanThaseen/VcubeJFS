package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class Else_If_Nested_If_Practise3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q21: Write a Java program to read an integer and check whether it is a two-digit number. Consider both positive and negative two-digit integers valid.
        int num21 = sc.nextInt();

        if (num21 >= 10 || num21 <= -10) {
            if (num21 >= 10 && num21 <= 99 || num21 >= -99 && num21 <= -10)
                System.out.println("Two-digit number");
            else
                System.out.println("Not a two-digit number");
        } else
            System.out.println("Not a two-digit number");


        // Q22: Write a Java program to read an integer and check whether its last digit is 5. The check should also work for negative numbers.
        int num22 = sc.nextInt();

        if (Math.abs(num22 % 10) == 5)
            System.out.println("Last digit is 5");
        else
            System.out.println("Last digit is not 5");


        // Q23: Write a Java program to read a positive three-digit integer and check whether all three digits are equal.
        int num23 = sc.nextInt();

        if (num23 >= 100 && num23 <= 999) {
            int first23 = num23 / 100;
            int second23 = (num23 / 10) % 10;
            int last23 = num23 % 10;

            if (first23 == second23 && second23 == last23)
                System.out.println("All digits are equal");
            else
                System.out.println("Digits are not all equal");
        } else
            System.out.println("Not a three-digit positive number");


        // Q24: Write a Java program to read a positive three-digit integer and check whether it is a palindrome. A three-digit number is a palindrome when its first and last digits are equal.
        int num24 = sc.nextInt();

        if (num24 >= 100 && num24 <= 999) {
            int first24 = num24 / 100;
            int last24 = num24 % 10;

            if (first24 == last24)
                System.out.println("Palindrome");
            else
                System.out.println("Not a palindrome");
        } else
            System.out.println("Not a three-digit positive number");


        // Q25: Write a Java program to check bank loan eligibility. The applicant must be at least 21 years old, have a monthly salary of at least 25000, and have a credit score of at least 700. Display the reason if a condition is not met.
        int age25 = sc.nextInt();
        double salary25 = sc.nextDouble();
        int creditScore25 = sc.nextInt();

        if (age25 >= 21) {
            if (salary25 >= 25000) {
                if (creditScore25 >= 700)
                    System.out.println("Loan eligible");
                else
                    System.out.println("Credit score is insufficient");
            } else
                System.out.println("Salary is insufficient");
        } else
            System.out.println("Age requirement not met");


        // Q26: Write a Java program to read the three sides of a triangle and check whether they can form a valid triangle. All sides must be positive, and the sum of any two sides must be greater than the third side.
        int a26 = sc.nextInt();
        int b26 = sc.nextInt();
        int c26 = sc.nextInt();

        if (a26 > 0 && b26 > 0 && c26 > 0) {
            if (a26 + b26 > c26 && a26 + c26 > b26 && b26 + c26 > a26)
                System.out.println("Valid triangle");
            else
                System.out.println("Invalid triangle");
        } else
            System.out.println("Invalid triangle");


        // Q27: Write a Java program to read the three sides of a triangle. First check whether the triangle is valid, then check whether it is equilateral (all three sides equal).
        int a27 = sc.nextInt();
        int b27 = sc.nextInt();
        int c27 = sc.nextInt();

        if (a27 > 0 && b27 > 0 && c27 > 0) {
            if (a27 + b27 > c27 && a27 + c27 > b27 && b27 + c27 > a27) {
                if (a27 == b27 && b27 == c27)
                    System.out.println("Equilateral triangle");
                else
                    System.out.println("Valid but not equilateral");
            } else
                System.out.println("Invalid triangle");
        } else
            System.out.println("Invalid triangle");


        // Q28: Write a Java program to read a character and check whether it is a special character, meaning it is neither an English alphabet letter nor a digit.
        char ch28 = sc.next().charAt(0);

        if ((ch28 >= 'A' && ch28 <= 'Z') || (ch28 >= 'a' && ch28 <= 'z'))
            System.out.println("Not a special character");
        else if (ch28 >= '0' && ch28 <= '9')
            System.out.println("Not a special character");
        else
            System.out.println("Special character");


        // Q29: Write a Java program to read an integer and check whether it is divisible by 10 but not divisible by 20.
        int num29 = sc.nextInt();

        if (num29 % 10 == 0) {
            if (num29 % 20 != 0)
                System.out.println("Divisible by 10 but not by 20");
            else
                System.out.println("Divisible by 20");
        } else
            System.out.println("Not divisible by 10");


        // Q30: Write a Java program to check scholarship eligibility. A student must score at least 90% and the family's annual income must be less than 300000.
        double score30 = sc.nextDouble();
        double income30 = sc.nextDouble();

        if (score30 >= 90) {
            if (income30 < 300000)
                System.out.println("Eligible for scholarship");
            else
                System.out.println("Income is above the limit");
        } else
            System.out.println("Score is below the requirement");
    }
}
