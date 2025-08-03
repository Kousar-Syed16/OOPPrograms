package com.codegnan.oopprograms;

public class GeometryDemo {

	public static void main(String[] args) {
		
		Geometry shape = new Geometry();
		shape.base=10;
		shape.height=6;
		shape.sideA=5;
		shape.sideB=6;
		shape.sideC=7;
		shape.radius=7;
		System.out.println("===Instance Methods===");
		
		double rectArea=shape.calculateRectangle(12, 5);
		System.out.println("Rectangle Area: "+rectArea);
		
		shape.printTrianglePerimeter(4.0, 3.0, 2.0);
		
		shape.displaydetials();
		
		System.out.println("Triangle Area: "+shape.getStoredTriangle());
		System.out.println();
		
		System.out.println("===Static Methods===");
		Geometry.printCircle(10.0);

	}

}
