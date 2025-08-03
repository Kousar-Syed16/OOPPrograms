package com.codegnan.oopprograms;

public class Parent {
//	public void methodOne() {
//	int x=10;
//	public void displayDetails() {
//		System.out.println("parent method");
	String name;
	int age;
	public Parent() {
		System.out.println("Parent class constructor");
	}
	public Parent(String name, int age) {
		this.name=name;
		this.age=age;
		System.out.println("Two arg constructor");
	}
}
