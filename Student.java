package com.codegnan.oopprograms;

public class Student {
	String name;
	int rollNumber;
	int[] marks;
	
	//default constructor
	public Student() {
		name = "unknown";
		rollNumber = 0;
		marks = new int[] {0, 0, 0};
	}
	
	//parameterized constructor
	public Student(String name, int rollNumber, int[] marks) {
		this.name = name;
		this.rollNumber = rollNumber;
		this.marks = new int[3];
	
	for(int i=0; i<3; i++) {
		this.marks[i] = marks[i];
	}
	
	}
	public void displayDetails() {
		System.out.println("Name: "+name);
		System.out.println("Roll number: "+rollNumber);
		System.out.println("Marks: ");
		for(int i=0; i<3; i++) {
			System.out.println("Subject "+(i+1)+" -> "+marks[i]);
		}
	}
	public int calculateTotal() {
		int total = 0;
		for(int mark:marks) {
			total += mark;
		}
		return total;
	}
	public double calculateAverage() {
		return calculateTotal()/3.0;
	}
}
