package com.codegnan.oopprograms;

public class Human {
	String name;//instance variables
	int age;
	Human(){
		name="arjun";
		age=50;
	}
	Human(String name, int age){
		this.name=name;
		this.age=age;
	}
	public static void main(String[] args) {
//		Human human1 = new Human();
//		System.out.println(human1.name+"------"+human1.age);
		Human human2 = new Human();
		human2.name="kousar";
		human2.age = 20;
		System.out.println(human2.name+"------"+human2.age);
		Human human3 = new Human();
		System.out.println(human3.name+"------"+human3.age);
		Human human4 = new Human("sunny",40);
		System.out.println(human4.name+"------"+human4.age);
	}

}
