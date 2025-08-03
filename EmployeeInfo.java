package com.codegnan.oopprograms;

import java.util.Scanner;

public class EmployeeInfo extends Employee2 {

	double salaryPerYear;
	
//	public EmployeeInfo(String employeeName, String designation, int yearsOfExperience, double salaryPerYear) {
//		super(employeeName, designation, yearsOfExperience);
//		this.employeeName = employeeName;
//		this.designation = designation;
//		this.yearsOfExperience = yearsOfExperience;
//		this.salaryPerYear = salaryPerYear;
//	}
	public EmployeeInfo() {
		super(" "," ",0);
	}
//	
	public void inputDetails() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Employee Name: ");
		this.employeeName = scanner.next();
		System.out.println("Enter employee designation: ");
		this.designation = scanner.next();
		System.out.println("Enter years of experience: ");
		this.yearsOfExperience = scanner.nextInt();
		System.out.println("Enter salary per year: ");
		this.salaryPerYear = scanner.nextDouble();
		scanner.close();
	}
	
	public void displayEmployeeInfo() {
		System.out.println("Employee Name: "+employeeName+" Designation: "+designation+" Years of Experience: "+yearsOfExperience+" Salary per Year: "+salaryPerYear);
	}
	
	public void calculateSalary() {
		double salary = salaryPerYear * yearsOfExperience;
		System.out.println("Salary: "+salary);
		System.out.println();
//		return yearsOfExperience * salaryPerYear;
	}
	

}
