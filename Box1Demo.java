package com.codegnan.oopprograms;

public class Box1Demo {

	public static void main(String[] args) {
		
		Box1 box1 = new Box1();
		double volume1 = box1.volume();
		System.out.println("Volume of box1 is: "+volume1);
		Box1 box2 = new Box1(5,10,15);
		double volume2 = box2.volume();
		System.out.println("Volume of box2 is: "+volume2);
		Box1 mycube = new Box1(5);
		double volume3 = mycube.volume();
		System.out.println("Volume of box3 is: "+volume3);
	}

}
