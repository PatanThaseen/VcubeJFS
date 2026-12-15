package com.javaFundamentals.methods.level2;

import java.util.Scanner;

public class StudentResultSystem {
	double totalMarks(int m1,int m2,int m3,int m4,int m5) {
		return m1+m2+m3+m4+m5;
	}
	double calculatePercentage(double totalMarks) {
		return (totalMarks/500)*100;
	}
	char getGrade(double percentage) {
		if(percentage>=90 && percentage<=100) {
			return 'A';
		}
		else if(percentage>=80 && percentage<=89) {
			return 'B';
		}
		else if(percentage>=70 && percentage<=79) {
			return 'C';
		}
		else if(percentage>=60 && percentage<=69) {
			return 'D';
		}
		else {
			return 'F';
		}
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student Name: ");
		String name=sc.nextLine();
		System.out.println("Enter student RollNO: ");
		int rollNo=sc.nextInt();
		System.out.println("Enter marks in English out of 100");
		int eng=sc.nextInt();
		System.out.println("Enter marks in Maths out of 100");
		int math=sc.nextInt();
		System.out.println("Enter marks in Science out of 100");
		int sci=sc.nextInt();
		System.out.println("Enter marks in Physice out of 100");
		int phy=sc.nextInt();
		System.out.println("Enter marks in Social out of 100");
		int social=sc.nextInt();
		
		StudentResultSystem s1=new StudentResultSystem();
		double total_marks=s1.totalMarks(eng,math,sci,phy,social);
		double percentage=s1.calculatePercentage(total_marks);
		char grade=s1.getGrade(percentage);
		System.out.println("Student name is:"+name);
		System.out.println("Total Marks:"+total_marks);
		System.out.println("Student Percentage is:"+percentage);
		System.out.println("Student Grade is:"+grade);
		
		
	}

}
