package com.codegnan.oopprograms;

public class Car {
	
	private String model;
	private int year;
	
	
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	public void displayDetails() {
		System.out.println("Model: "+model);
		System.out.println("Year: "+year);
	}
	
}
