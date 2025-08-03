package com.codegnan.oopprograms;

public class Main_01 {

	public static void main(String[] args) {
		//case-1
//		Employee1 emp1 = new Employee1();
//		emp1.displayDetails();
		
		//case-2
//		Manager m1 = new Manager("arjun", 50000.0, "java");
//		m1.displayDetails();
//		System.out.println();
//		m1.displayDetails_01();
		
		//case-3
//		Developer d1 = new Developer("malli", 700000, "java programming language");
//		d1.displayDetails();
//		System.out.println();
//		d1.displayDetails_02();
		
		//case-4(subtyping)
		Employee1 emp1 = new Manager("sunny", 75000, "python");
		emp1.displayDetails();
		System.out.println();
		Employee1 emp2 = new Developer("bunny",80000,".net");
		emp2.displayDetails();
		
	}

}
