package com.codegnan.oopprograms;

public class OverloadDemo {

	public static void main(String[] args) {
		
		Test t = new Test();
		t.test();
		t.test(10.0, 20.0);
		t.test(10);
		System.out.println("Square is "+t.test(4.0));
	}

}
