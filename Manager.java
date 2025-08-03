package com.codegnan.oopprograms;
//sub class
public class Manager extends Employee1 {
	
	String department;
	
	public Manager(String name, double salary, String department) {
		this.name = name;
		this.salary = salary;
		this.department = department;
	}
	
	public void displayDetails_01() {
		System.out.println("Manager details");
		System.out.println("-----------------");
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
		System.out.println("Department: "+department);
	}
}
