package com.codegnan.oopprograms;

import java.util.Scanner;

public class CarDemo {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		Car car1 = new Car();
		System.out.println("Enter model: ");
		String m = scanner.next();
		System.out.println("Enter year: ");
		int y = scanner.nextInt();
		
		car1.setModel(m);
		car1.setYear(y);
		System.out.println("Car detials");
		System.out.println(car1.getModel()+"----"+car1.getYear());
		
		car1.displayDetails();
		scanner.close();
	}

}
