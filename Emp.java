package com.codegnan.oopprograms;

public class Emp {
	
	private int employeeId;
	private String name;
	private double salary;
	
	public Emp(int employeeId, String name, double salary) {
		this.employeeId = employeeId;
		this.name = name;
		this.salary = salary;
	}
	
	public Emp() {
		super();
	}

	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		if(salary>0) {
			this.salary = salary;
		} else {
			System.out.println("Salary must be positive.");
		}
		
	}
	
	public void displayEmployeeDetails() {
		System.out.println("Employee Details");
		System.out.println("Employee id: "+employeeId);
		System.out.println("Employee name: "+name);
		System.out.println("Employee salary: "+salary);
	}
	
}
