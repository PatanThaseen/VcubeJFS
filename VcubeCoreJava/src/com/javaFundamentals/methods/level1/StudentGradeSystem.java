package com.javaFundamentals.methods.level1;

import java.util.Scanner;

//1. Student Grade System	calculateTotal(), calculateAverage(), displayResult()

public class StudentGradeSystem {
	// 1. Student Grade System methods
	void getStdInfo(String name, int rollNo, int maths, int physics, int chemistry, int english, int sanskrit) {
		int totalMarks=totalMarksCalc(maths, physics, chemistry, english, sanskrit);
		double average = calculateAverage(totalMarks);
		
		System.out.println("Student Name: "+name);
		System.out.println("Roll Number: "+rollNo);
		System.out.println("Total Marks: "+totalMarks);
		System.out.println("Average: "+average);

	}
	 // 1. Calculate Total marks
	int totalMarksCalc(int maths,int physics,int chemistry,int english,int sanskrit) {
		int totalMarks=maths+physics+chemistry+english+sanskrit;
		return totalMarks;
	}
	// 2. Calculate Average
    double calculateAverage(int totalMarks) {
        return totalMarks / 5.0;
    }
	public static void main(String[] args) {
		// 1. Student Grade System variables
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter student name: ");
		String name = sc.nextLine();
		System.out.println("Enter student rollno: ");
		int rollNo = sc.nextInt();
		System.out.println("Enter student marks: ");
		System.out.println("student marks in Maths: ");
		int maths = sc.nextInt();
		System.out.println("student marks in Physics: ");
		int physics = sc.nextInt();
		System.out.println("student marks in chemistry: ");
		int chemistry = sc.nextInt();
		System.out.println("student marks in English: ");
		int english = sc.nextInt();
		System.out.println("student marks in Sanskrit: ");
		int sanskrit = sc.nextInt();
		
		StudentGradeSystem student = new StudentGradeSystem();
        student.getStdInfo(name, rollNo, maths, physics, chemistry, english, sanskrit);

        sc.close();
		
	}

}
