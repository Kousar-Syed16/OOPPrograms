package com.codegnan.oopprograms;

public class EmpDemo {

	public static void main(String[] args) {
		Emp emp1 = new Emp(201, "arjun", 40000.0);
		emp1.displayEmployeeDetails();
		System.out.println();
		emp1.setEmployeeId(203);
		emp1.setName("virat");
		emp1.setSalary(20000);
		emp1.displayEmployeeDetails();
		System.out.println();
		Emp emp2 = new Emp();
		emp2.setEmployeeId(404);
		emp2.setName("kohli");
		emp2.setSalary(-70000);
		emp2.displayEmployeeDetails();
	}

}
