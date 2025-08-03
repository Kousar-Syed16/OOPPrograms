package com.codegnan.oopprograms;

import java.util.Scanner;

public class Patient extends Person{
	String patientId;
	String illness;
	int daysAdmitted;
	double dailyCharge;
	public Patient(String name, int age, String patientId, String illness, int daysAdmitted, double dailyCharge) {
		super(name, age);
		this.patientId = patientId;
		this.illness = illness;
		this.daysAdmitted = daysAdmitted;
		this.dailyCharge = dailyCharge;
	}
	public void inputPatientDetails() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter patient name: ");
		this.name = scanner.next();
		System.out.println("Enter age: ");
		this.age = scanner.nextInt();
		System.out.println("Enter patient ID: ");
		this.patientId = scanner.next();
		System.out.println("Enter illness: ");
		this.illness = scanner.next();
		System.out.println("Enter days admitted: ");
		this.daysAdmitted = scanner.nextInt();
		System.out.println("Enter daily charges: ");
		this.dailyCharge = scanner.nextDouble();
		scanner.close();
	}
	public void displayPatientInfo() {
		System.out.println("Patient Info: ");
		System.out.println("Name: "+this.name);
		System.out.println("Age: "+this.age);
		System.out.println("Illness: "+this.illness);
		System.out.println("Days Admitted: "+this.daysAdmitted);
		double totalBill = daysAdmitted * dailyCharge;
		System.out.println("Total Bill: "+totalBill);
	}
	public void calculateBill() {
		double totalBill = daysAdmitted * dailyCharge;
		System.out.println("Total bill for"+daysAdmitted+"days is "+totalBill);
	}
}
