package com.codegnan.oopprograms;

public class BoxDemo3 {

	public static void main(String[] args) {
		Box box1 = new Box();
		System.out.println(box1.volume1());
		Box box2 = new Box();
		System.out.println(box2.volume1());
		Box box3 = new Box();
		System.out.println(box3.volume1());
		//parameterized constructor
		Box box4 = new Box(10,10,10);
		System.out.println(box4.volume1());
		Box box5 = new Box(5,2,3);
		System.out.println(box5.volume1());
		Box box6 = new Box(box5);
		System.out.println(box6.volume1());
	}

}
