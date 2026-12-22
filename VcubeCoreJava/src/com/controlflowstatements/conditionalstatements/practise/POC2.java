package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

// 5. Advanced College Admission & Scholarship Management System
public class POC2 {
    // Eligibility thresholds (marked static so main can access them)
    static final int MAX_AGE = 22;
    static final String REQUIRED_QUAL = "intermediate";
    static final double MIN_PERCENTAGE = 90.0;
    static final double MAX_CUTOFF_RANK = 5000;
    static final String TARGET_BRANCH = "CSE";
    static int availableSeats = 50;
    static final double MAX_INCOME_FOR_SCHOLARSHIP = 300000;
    static final double BASE_TUITION_FEE = 100000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to 5. Advanced College Admission & Scholarship Management System");

        System.out.print("Enter the name of the student: ");
        String name = sc.nextLine();

        System.out.print("Enter the age of the student: ");
        int age = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter qualification (e.g., intermediate): ");
        String qual = sc.nextLine();

        System.out.print("Enter preferred branch (e.g., CSE): ");
        String branch = sc.nextLine();

        System.out.print("Enter percentage: ");
        double percentage = sc.nextDouble();

        System.out.print("Enter entrance rank: ");
        double rank = sc.nextDouble();

        System.out.print("Enter annual family income: ");
        double familyIncome = sc.nextDouble();

        System.out.println("\n--- Application Evaluation for " + name + " ---");

        // Nested if & else-if admission check
        if (age <= MAX_AGE && age >= 17) {
            if (qual.equalsIgnoreCase(REQUIRED_QUAL)) {
                if (branch.equalsIgnoreCase(TARGET_BRANCH) && availableSeats > 0) {
                    if (percentage >= MIN_PERCENTAGE && rank <= MAX_CUTOFF_RANK) {
                        availableSeats--; // Reserve a seat
                        System.out.println("Status: ADMITTED to " + TARGET_BRANCH);
                        System.out.println("Remaining Seats: " + availableSeats);

                        // Scholarship calculation using else-if ladder
                        double scholarshipPercent = 0;
                        if (familyIncome <= MAX_INCOME_FOR_SCHOLARSHIP) {
                            if (percentage >= 98 && rank <= 500) {
                                scholarshipPercent = 100;
                            } else if (percentage >= 95 && rank <= 2000) {
                                scholarshipPercent = 75;
                            } else {
                                scholarshipPercent = 50;
                            }
                        } else {
                            if (rank <= 500) {
                                scholarshipPercent = 25; // Merit-only scholarship
                            } else {
                                scholarshipPercent = 0;
                            }
                        }

                        double discount = (BASE_TUITION_FEE * scholarshipPercent) / 100;
                        double finalFee = BASE_TUITION_FEE - discount;

                        System.out.println("Scholarship Awarded: " + scholarshipPercent + "%");
                        System.out.println("Final Payable Fee: " + finalFee);

                    } else {
                        System.out.println("Status: REJECTED (Does not meet 90% marks or <= 5000 rank cutoff)");
                    }
                } else {
                    System.out.println("Status: REJECTED (Branch unavailable or no seats left)");
                }
            } else {
                System.out.println("Status: REJECTED (Qualification must be Intermediate)");
            }
        } else {
            System.out.println("Status: REJECTED (Age must be between 17 and " + MAX_AGE + ")");
        }

        sc.close();
    }
}
