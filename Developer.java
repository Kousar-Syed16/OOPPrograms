package com.codegnan.oopprograms;

public class Developer extends Employee1 {
	
	String progLang;
	
	public Developer(String name, double salary, String progLang) {
		this.name = name;
		this.salary = salary;
		this.progLang = progLang;
	}
	
	public void displayDetails_02() {
		System.out.println("Developer details");
		System.out.println("--------------------");
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
		System.out.println("Programming Language: "+progLang);
	}
}
