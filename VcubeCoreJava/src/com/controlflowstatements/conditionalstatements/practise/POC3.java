package com.controlflowstatements.conditionalstatements.practise;

import java.util.Scanner;

public class POC3 {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== ADVANCED COLLEGE ADMISSION & SCHOLARSHIP SYSTEM ===");

        // 1. Collect Student Details
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Entrance Exam Score (0 - 100): ");
        double entranceScore = sc.nextDouble();

        System.out.print("Enter 12th Grade Percentage (0 - 100): ");
        double twelfthPercent = sc.nextDouble();

        System.out.print("Enter Annual Family Income (in ₹): ");
        double familyIncome = sc.nextDouble();

        System.out.print("Are you a National-level Sports Player? (1 for Yes, 0 for No): ");
        int sportsQuota = sc.nextInt();

        System.out.println("\nSelect Desired Stream:");
        System.out.println("1. Computer Science & Engineering (Base Fee: ₹1,50,000)");
        System.out.println("2. Electronics & Communication (Base Fee: ₹1,20,000)");
        System.out.println("3. Mechanical Engineering (Base Fee: ₹1,00,000)");
        System.out.print("Enter Stream Choice (1-3): ");
        int streamChoice = sc.nextInt();

        // 2. Validate Inputs First
        if (entranceScore < 0 || entranceScore > 100 || twelfthPercent < 0 || twelfthPercent > 100 || familyIncome < 0) {
            System.out.println("\n[Error] Invalid marks or income entered. Please restart and enter valid values.");
        } else {
            double baseFee = 0;
            String streamName = "";
            boolean validStream = true;

            // 3. Determine Stream & Base Fee using if - else if
            if (streamChoice == 1) {
                streamName = "Computer Science & Engineering";
                baseFee = 150000;
            } else if (streamChoice == 2) {
                streamName = "Electronics & Communication";
                baseFee = 120000;
            } else if (streamChoice == 3) {
                streamName = "Mechanical Engineering";
                baseFee = 100000;
            } else {
                validStream = false;
                System.out.println("\n[Error] Invalid stream selection.");
            }

            // 4. Nested if to check Admission Eligibility
            if (validStream) {
                System.out.println("\n--- EVALUATING ADMISSION FOR " + name.toUpperCase() + " ---");

                // Minimum criteria: 12th >= 60% AND Entrance >= 50 (or Sports Quota relaxation)
                if (twelfthPercent >= 60 && entranceScore >= 50) {
                    
                    // Stream-specific cutoff check (Nested if)
                    boolean streamEligible = false;
                    if (streamChoice == 1) {
                        if (entranceScore >= 75 && twelfthPercent >= 75) {
                            streamEligible = true;
                        } else {
                            System.out.println("Status: NOT ELIGIBLE for CSE (Requires 75% in both 12th and Entrance).");
                        }
                    } else if (streamChoice == 2) {
                        if (entranceScore >= 65 && twelfthPercent >= 65) {
                            streamEligible = true;
                        } else {
                            System.out.println("Status: NOT ELIGIBLE for ECE (Requires 65% in both 12th and Entrance).");
                        }
                    } else if (streamChoice == 3) {
                        streamEligible = true; // Already passed base 60/50 criteria
                    }

                    // 5. Calculate Scholarship if Eligible for Stream (Nested if - else if)
                    if (streamEligible) {
                        double scholarshipPercent = 0;
                        String scholarshipType = "None";

                        // Merit-based Scholarship
                        if (entranceScore >= 90 && twelfthPercent >= 90) {
                            scholarshipPercent = 75;
                            scholarshipType = "Chancellor's Merit Scholarship (75%)";
                        } else if (entranceScore >= 80 && twelfthPercent >= 80) {
                            scholarshipPercent = 50;
                            scholarshipType = "Dean's Merit Scholarship (50%)";
                        } else {
                            // Need-based / Income Scholarship (Nested if)
                            if (familyIncome <= 250000) {
                                scholarshipPercent = 40;
                                scholarshipType = "Financial Aid Grant (40%)";
                            } else if (familyIncome <= 500000) {
                                scholarshipPercent = 20;
                                scholarshipType = "Partial Financial Aid (20%)";
                            }
                        }

                        // Additional Sports Quota Bonus (Nested if)
                        if (sportsQuota == 1) {
                            if (scholarshipPercent + 15 <= 100) {
                                scholarshipPercent = scholarshipPercent + 15;
                                scholarshipType = scholarshipType + " + Sports Quota Bonus (15%)";
                            } else {
                                scholarshipPercent = 100;
                                scholarshipType = "Full Tuition Waiver (100% Cap)";
                            }
                        }

                        // 6. Final Fee Calculation & Summary Output
                        double discountAmount = (baseFee * scholarshipPercent) / 100;
                        double finalPayableFee = baseFee - discountAmount;

                        System.out.println("Admission Status : APPROVED");
                        System.out.println("Allotted Stream  : " + streamName);
                        System.out.println("Base Tuition Fee : ₹" + baseFee);
                        System.out.println("Scholarship      : " + scholarshipType);
                        System.out.println("Discount Amount  : ₹" + discountAmount);
                        System.out.println("Final Net Fee    : ₹" + finalPayableFee);
                    }

                } else {
                    System.out.println("Admission Status : REJECTED");
                    System.out.println("Reason           : Minimum eligibility requires 60% in 12th and 50 in Entrance Exam.");
                }
            }
        }

        sc.close();
    }

}
