package com.codegnan.oopprograms;

public class StudentDemo {

	public static void main(String[] args) {
		Student student1 = new Student();
		student1.displayDetails();
		Student student2 = new Student("john",12, new int[] {3,2,1});
		student2.displayDetails();
		System.out.println(student2.calculateTotal());
		Student student3 = new Student("john",12, new int[] {3,2,1});
		System.out.println(student3.calculateAverage());
	}

}
