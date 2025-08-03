package com.codegnan.oopprograms;

public class Employee {
	int id;
	String name;
	String department;
	//default constructor
	public Employee() {
		this(0,"unknown");
		System.out.println("Default constructor.");
	}
	
	public Employee(int id, String name) {
		this(id, name, "unassigned");
		System.out.println("2 parameters constructor.");
	}
	
	public Employee(int id, String name, String department) {
		this.id=id;
		this.name=name;
		this.department=department;
		System.out.println("3-arg constructor.");
	}
	
	public void displayDetails() {
		System.out.println("Employee id: "+id);
		System.out.println("Name: "+name);
		System.out.println("Department: "+department);
	}
}
