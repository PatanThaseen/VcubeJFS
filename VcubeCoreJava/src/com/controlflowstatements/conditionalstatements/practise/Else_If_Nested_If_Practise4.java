package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class Else_If_Nested_If_Practise4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Q31: Write a Java program to read a shopping amount. If the amount is 5000 or more, calculate and display a 10% discount. Otherwise, display zero discount.
        double amount31 = sc.nextDouble();

        if (amount31 >= 5000)
            System.out.println("Discount: " + (amount31 * 0.10));
        else
            System.out.println("Discount: 0");


        // Q32: Write a Java program to calculate an electricity bill. If consumption is up to and including 100 units, charge 2 per unit. If consumption is more than 100 units, charge 5 per unit for the entire consumption.
        double units32 = sc.nextDouble();

        if (units32 < 0)
            System.out.println("Invalid units");
        else if (units32 <= 100)
            System.out.println("Bill: " + (units32 * 2));
        else
            System.out.println("Bill: " + (units32 * 5));


        // Q33: Write a Java program to check whether an order qualifies for free delivery. Free delivery is available if the order amount is at least 499 or the customer has premium membership.
        double orderAmount33 = sc.nextDouble();
        boolean premiumMember33 = sc.nextBoolean();

        if (orderAmount33 >= 499 || premiumMember33)
            System.out.println("Free delivery");
        else
            System.out.println("Delivery charge applicable");


        // Q34: Write a Java program to read a person's age and check whether the person is allowed to watch a movie restricted to people aged 18 and above.
        int age34 = sc.nextInt();

        if (age34 >= 18)
            System.out.println("Allowed to watch the movie");
        else
            System.out.println("Not allowed to watch the movie");


        // Q35: Write a Java program to calculate an employee bonus. Employees with at least 5 years of experience receive a bonus equal to 10% of their salary. Others receive no bonus.
        int experience35 = sc.nextInt();
        double salary35 = sc.nextDouble();

        if (experience35 >= 5)
            System.out.println("Bonus: " + (salary35 * 0.10));
        else
            System.out.println("Bonus: 0");


        // Q36: Write a Java program to read a battery percentage and display whether charging is required. Charging is required below 20%. Reject percentages outside 0 to 100.
        int battery36 = sc.nextInt();

        if (battery36 < 0 || battery36 > 100)
            System.out.println("Invalid battery percentage");
        else if (battery36 < 20)
            System.out.println("Charging required");
        else
            System.out.println("Battery level is sufficient");


        // Q37: Write a Java program to validate a login using a saved username and password. Read the entered username and password and display whether login succeeded or which credential is incorrect.
        String username37 = sc.next();
        String password37 = sc.next();

        String savedUsername37 = "admin";
        String savedPassword37 = "java123";

        if (username37.equals(savedUsername37)) {
            if (password37.equals(savedPassword37))
                System.out.println("Login successful");
            else
                System.out.println("Incorrect password");
        } else
            System.out.println("Incorrect username");


        // Q38: Write a Java program to process a bank withdrawal. The withdrawal amount must be positive and must not exceed the available account balance.
        double balance38 = sc.nextDouble();
        double withdrawal38 = sc.nextDouble();

        if (withdrawal38 > 0) {
            if (withdrawal38 <= balance38)
                System.out.println("Withdrawal successful. Remaining balance: " + (balance38 - withdrawal38));
            else
                System.out.println("Insufficient balance");
        } else
            System.out.println("Invalid withdrawal amount");


        // Q39: Write a Java program to read a person's age and check whether the person qualifies for a senior citizen discount. The minimum qualifying age is 60.
        int age39 = sc.nextInt();

        if (age39 >= 60)
            System.out.println("Senior citizen discount applicable");
        else
            System.out.println("Senior citizen discount not applicable");


        // Q40: Write a Java program to calculate a cab fare. For a distance up to and including 10 km, charge a flat fare of 100. For a distance above 10 km, charge 15 per kilometre for the entire distance. Reject negative distances.
        double distance40 = sc.nextDouble();

        if (distance40 < 0)
            System.out.println("Invalid distance");
        else if (distance40 <= 10)
            System.out.println("Fare: 100");
        else
            System.out.println("Fare: " + (distance40 * 15));
    }
}
