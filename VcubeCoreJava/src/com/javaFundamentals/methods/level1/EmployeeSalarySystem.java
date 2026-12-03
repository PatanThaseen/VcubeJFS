package com.javaFundamentals.methods.level1;

import java.util.Scanner;

public class EmployeeSalarySystem {

    double calculateHRA(double basicSal) {
        return (basicSal * 20) / 100;
    }

    double calculateDA(double basicSal) {
        return (basicSal * 10) / 100;
    }

    double calculatePF(double basicSal) {
        return (basicSal * 12) / 100;
    }

    double calculateGrossSalary(double basicSal) {
        return basicSal + calculateHRA(basicSal) + calculateDA(basicSal);
    }

    double calculateNetSalary(double basicSal) {
        return calculateGrossSalary(basicSal) - calculatePF(basicSal);
    }

    void getEmpInfo(String name, int id, double basicSal) {
        System.out.println("--- Salary Slip ---");
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID   : " + id);
        System.out.println("Basic Salary  : " + basicSal);
        System.out.println("HRA (20%)     : " + calculateHRA(basicSal));
        System.out.println("DA (10%)      : " + calculateDA(basicSal));
        System.out.println("Gross Salary  : " + calculateGrossSalary(basicSal));
        System.out.println("PF (12%)      : " + calculatePF(basicSal));
        System.out.println("Net Salary    : " + calculateNetSalary(basicSal));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Basic Salary: ");
        double basicSal = sc.nextDouble();

        EmployeeSalarySystem emp1 = new EmployeeSalarySystem();
        emp1.getEmpInfo(name, id, basicSal);

        sc.close();
    }
}
