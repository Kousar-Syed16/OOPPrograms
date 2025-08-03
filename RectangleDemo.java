package com.codegnan.oopprograms;

public class RectangleDemo {

	public static void main(String[] args) {
		
		Rectangle r1 = new Rectangle();
		r1.setDim(5, 6);
		System.out.println("Area is "+r1.Area());
		System.out.println("Perimeter is "+r1.Perimeter());
		
		
		Rectangle r2 = new Rectangle();
		r2.length=4;
		r2.breadth=6;
		System.out.println("Area of the rectangle "+r2.Area());
		System.out.println("Perimeter of the rectangle "+r2.Perimeter());		
				

	}

}
