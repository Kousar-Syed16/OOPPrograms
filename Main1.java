package com.codegnan.oopprograms;

public class Main1 {

	public static void main(String[] args) {
		
		Human1 human1= new Human1();
		human1.setName("arjun");
		human1.setEmail("arjun@123");
		System.out.println(human1.getName()+"----"+human1.getEmail());
		human1.displayDetails();

	}

}
