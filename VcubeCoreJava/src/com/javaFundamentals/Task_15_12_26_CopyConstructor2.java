package com.javaFundamentals;
/*
Create an "Employee" class with "employeeId", "employeeName", and "salary". 
Create a parameterized constructor and a copy constructor to copy the details 
of an existing employee into a new object. 
Generate a unique employee ID for every new object using a static counter.
*/
public class Task_15_12_26_CopyConstructor2 {
	
	static int idCounter=0;

	int empId;
	String empName;
	double salary;
	// Parameterized constructor
	Task_15_12_26_CopyConstructor2(String empName,double salary){
		idCounter++;
		this.empId=idCounter;
		this.empName=empName;
		this.salary=salary;
	}
	
	// Copy constructor
	Task_15_12_26_CopyConstructor2(Task_15_12_26_CopyConstructor2 obj){
		this.empId=obj.empId;
		this.empName=obj.empName;
		this.salary=obj.salary;
	}
	void dispaly() {
		System.out.println("Employee id is: "+empId);
		System.out.println("Employee name is: "+empName);
		System.out.println("Employee salary is: "+salary);
	}
	public static void main(String[] args) {
		Task_15_12_26_CopyConstructor2 e1=new Task_15_12_26_CopyConstructor2("Thaseen",100000);
		Task_15_12_26_CopyConstructor2 e2=new Task_15_12_26_CopyConstructor2("Mahira",200000);
		Task_15_12_26_CopyConstructor2 e3=new Task_15_12_26_CopyConstructor2("Thanjeela",300000);
		//Passing obj3 as a copy to obj 4
		Task_15_12_26_CopyConstructor2 e4=new Task_15_12_26_CopyConstructor2(e3);
		
		e1.dispaly();
		e2.dispaly();
		e3.dispaly();
		e4.dispaly();
	}

}
