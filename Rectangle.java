package com.codegnan.oopprograms;

public class Rectangle {

	double length;//instance variables
	double breadth;
	
	public void setDim(double length, double breadth) {
		this.length=length;
		this.breadth=breadth;	
	}
	
	public double Area() {
		return length*breadth;
	}
	
	public double Perimeter() {
		return 2*(length+breadth);
	}
	
}
