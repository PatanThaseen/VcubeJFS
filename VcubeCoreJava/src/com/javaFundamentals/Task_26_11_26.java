package com.javaFundamentals;
/*
1. Write the keywords with one line explanation on paper.
2. Write a Java program to calculate a student's percentage and bonus score using type casting:

		1. Declare int totalMarks and int obtainedMarks .
		
		2. Calculate the exact double percentage using (use type casting to avoid integer division).
		
		3. Declare double bonusScore
		
		4. Cast bonusScore to an int variable named roundedBonus.
		
		5. Print the percentage, original bonus, and rounded bonus.
*/

public class Task_26_11_26 {

	public static void main(String[] args) {
		
		  // 1. Declare int totalMarks and int obtainedMarks
        int totalMarks = 500;
        int obtainedMarks = 435;

        // 2. Calculate the exact double percentage using type casting
        double percentage = ((double) obtainedMarks / totalMarks) * 100;

        // 3. Declare double bonusScore
        double bonusScore = 4.75;

        // 4. Cast bonusScore to an int variable named roundedBonus
        int roundedBonus = (int) bonusScore;

        // 5. Print the percentage, original bonus, and rounded bonus
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Original Bonus: " + bonusScore);
        System.out.println("Rounded Bonus: " + roundedBonus);
	}

}
