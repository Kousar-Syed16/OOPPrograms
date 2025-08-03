package com.codegnan.oopprograms;

public class Box1 {

	double width;
	double height;
	double depth;
	
	public Box1(double height, double width, double depth) {
		this.height = height;
		this.width = width;
		this.depth = depth;
	}
	
	public Box1() {
		width = -1;
		height = -11;
		depth = -1;
	}
	
	public Box1(double length) {
		width = height = depth = length;
	}
	
	public double volume() {
		return width*depth*height;
	}
}
