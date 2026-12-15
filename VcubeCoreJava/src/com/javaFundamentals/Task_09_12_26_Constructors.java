package com.javaFundamentals;
/*
1.Write a Java program to take Variables as EmployeeName , Salary, and CompanyName 

Pass the values while creating an object and assign the local values to class level data members 

Take the display method to display each object data 
*/
public class Task_09_12_26_Constructors {
	String employeeName;
	double salary; 
	String companyName;
	// no-arg constructor
	Task_09_12_26_Constructors(){
		System.out.println("No arg constructor called!!");
	}
	
	// one-arg constructor
	Task_09_12_26_Constructors(String empName){
		System.out.println("one arg constructor called!!");
		this.employeeName=empName;
	}
	
	// two-arg constructor
	Task_09_12_26_Constructors(String empName,double sal){
		System.out.println("two arg constructor called!!");
		this.employeeName=empName;
		this.salary=sal;
	}
	
	// three-arg constructor
	Task_09_12_26_Constructors(String empName,double sal,String companyName){
		System.out.println("three arg constructor called!!");
		this.employeeName=empName;
		this.salary=sal;
		this.companyName=companyName;
	}
	
	public void display() {
		System.out.println("Employee name is: "+this.employeeName);
		System.out.println("Salary is: "+this.salary);
		System.out.println("Company name is: "+this.companyName);
		System.out.println("******************************************");
	}
	
	
	public static void main(String[] args) {
		Task_09_12_26_Constructors c1=new Task_09_12_26_Constructors();
		c1.display();
		Task_09_12_26_Constructors c2=new Task_09_12_26_Constructors("Thaseen");
		c2.display();
		Task_09_12_26_Constructors c3=new Task_09_12_26_Constructors("Thaseen",100000,"Amazon");
		c3.display();
		Task_09_12_26_Constructors c4=new Task_09_12_26_Constructors("kulsum",200000,"Salesforce");
		c4.display();		
		
	}

}