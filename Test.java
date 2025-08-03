package com.codegnan.oopprograms;

public class Test {

	public void test() {
		System.out.println("Zero argument.");
	}
	
	public void test(int a) {
		System.out.println("A value: "+a);
	}
	
	public void test(double a, double b) {
		System.out.println("A and B is "+a+", "+b);
	}
	
	public double test(double d) {
		return d*d;
	}
}
