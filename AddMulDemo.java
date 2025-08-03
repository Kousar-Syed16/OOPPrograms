package com.codegnan.oopprograms;

import java.util.Scanner;

public class AddMulDemo {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter number1: ");
		int num1 = scanner.nextInt();
		System.out.println("Enter number2: ");
		int num2 = scanner.nextInt();
		My_Calculation c = new My_Calculation(num1, num2);
		int sum = c.addition();
		System.out.println(sum);
		int mul = c.multiplication();
		System.out.println(mul);
		scanner.close();
	}

}
