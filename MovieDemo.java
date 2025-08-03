package com.codegnan.oopprograms;

public class MovieDemo {

	public static void main(String[] args) {
		Movie m1 = new Movie();
		m1.title = "Avatar";
		m1.director = "Unknown";
		m1.releaseYear = 2023;
		m1.displayDetails();
		
		Movie m2 = new Movie();
		m2.title = "Mom";
		m2.director = "John";
		m2.releaseYear = 2009;
		m2.displayDetails();

	}

}

