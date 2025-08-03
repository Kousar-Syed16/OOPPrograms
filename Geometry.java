package com.codegnan.oopprograms;

public class Geometry {
	double base, height;
	double sideA, sideB, sideC;
	double radius;
	
	//-------------Instance Methods------------//
	
	// with return and with parameters
	public double calculateRectangle(double length, double width) {
		return length*width;
	}
	
	//without return and with parameters
	public void printTrianglePerimeter(double a, double b, double c) {
		double perimeter=a+b+c;
		System.out.println("Traingle Perimeter: "+perimeter);
	}
	
	//without return and without parameters
	public void displaydetials() {
		System.out.println("Stored Dimensions");
		System.out.println("Base "+base+"Height "+height);
		System.out.println("Sides "+sideA+", "+sideB+", "+sideC);
		System.out.println("Radius "+radius);
	}
	
	//with return and without parameters
	public double getStoredTriangle() {
		return 0.5*base*height;
	}
	
	
	//------------Static Methods-----------//
	
	//with return and with parameters
	public static double calculateCircleArea(double radius) {
		return 3.14*radius*radius;
	}
	
	//without return and with parameters
	public static void printCircle(double radius) {
		double circumference=2*3.14*radius;
		System.out.println("Circle circumference: "+circumference);
	}
	
	//without return and without parameter
	public static void printFixedTrapiziedArea() {
		double a=8, b=4, h=3;
		double area=((a+b)/2)*h;
		System.out.println("Trapizied Area: "+area);
	}
	
	//with return and without parameter
	public static double TriangleArea() {
		double base =5, height=4;
		return 0.5*base*height;
	}
}
