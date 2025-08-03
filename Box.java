package com.codegnan.oopprograms;

public class Box {
	
	double width;//instance variables
	double height;
	double depth;
	
	//method without parameters and without return
//	public void volume() {
//		System.out.println("Volume is");
//		System.out.println(height*width*depth);
//	}
	
	//constructors
	
	//default constructor
	public Box() {
		System.out.println("Constructor called");
		width=20;
		height=10;
		depth=10;
	}
	
	//parameterized constructor
	public Box(double height, double width, double depth) {
		this.height = height;
		this.width = width;
		this.depth = depth;
	}
	public double volume1() {
		return height*width*depth;
	}
	
	//copy constructor
	Box(Box obj){
		height = obj.height;
		width = obj.width;
		depth = obj.depth;
		
	}
	
	//end
	
	public void setDim(double height, double width, double depth) {
		this.height=height;
		this.width=width;
		this.depth=depth;
	}
	
	
	//method with return without parameters
	public double volume() {
		return height * width * depth;
	}
}
