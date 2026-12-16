package com.javaFundamentals;
/*
Write a Java program to create a class Student with a no-argument constructor 
to initialize and display student details.*/
public class Task_07_12_26_Constructors {
	int id;
    String name;
    String course;

    public Task_07_12_26_Constructors() {
        id = 101;
        name = "Thaseen";
        course = "Computer Science";
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
    	Task_07_12_26_Constructors student1 = new Task_07_12_26_Constructors();
        
        student1.displayDetails();
    }

}
