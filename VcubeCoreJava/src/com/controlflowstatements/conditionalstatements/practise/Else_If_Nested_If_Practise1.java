package com.controlflowstatements.conditionalstatements.practise;


import java.util.Scanner;

public class Else_If_Nested_If_Practise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q1: Positive, negative, or zero
        {
            int num = sc.nextInt();
            if (num > 0)
                System.out.println("Positive");
            else if (num < 0)
                System.out.println("Negative");
            else
                System.out.println("Zero");
        }

        // Q2: Even or odd
        {
            int n = sc.nextInt();
            if (n % 2 == 0)
                System.out.println("Even");
            else
                System.out.println("Odd");
        }

        // Q3: Eligible to vote
        {
            int age = sc.nextInt();
            if (age >= 18)
                System.out.println("Eligible to vote");
            else
                System.out.println("Not eligible to vote");
        }

        // Q4: Pass or fail
        {
            int marks = sc.nextInt();
            if (marks >= 35)
                System.out.println("Pass");
            else
                System.out.println("Fail");
        }

        // Q5: Greater of two numbers
        {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a > b)
                System.out.println(a);
            else if (b > a)
                System.out.println(b);
            else
                System.out.println("Both are equal");
        }

        // Q6: Smaller of two numbers
        {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a < b)
                System.out.println(a);
            else if (b < a)
                System.out.println(b);
            else
                System.out.println("Both are equal");
        }

        // Q7: Equal or different
        {
            int a = sc.nextInt();
            int b = sc.nextInt();
            if (a == b)
                System.out.println("Equal");
            else
                System.out.println("Different");
        }

        // Q8: Uppercase letter check
        {
            char ch = sc.next().charAt(0);
            if (ch >= 'A' && ch <= 'Z')
                System.out.println("Uppercase letter");
            else
                System.out.println("Not an uppercase letter");
        }

        // Q9: Vowel or consonant
        {
            char ch = sc.next().charAt(0);
            if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                        || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
                    System.out.println("Vowel");
                else
                    System.out.println("Consonant");
            } else {
                System.out.println("Not an alphabet");
            }
        }

        // Q10: Divisible by 5
        {
            int n2 = sc.nextInt();
            if (n2 % 5 == 0)
                System.out.println("Divisible by 5");
            else
                System.out.println("Not divisible by 5");
        }

        sc.close();
    }
}
