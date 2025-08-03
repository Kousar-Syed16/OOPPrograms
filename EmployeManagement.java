package com.codegnan.oopprograms;

public class EmployeManagement {

	public static void main(String[] args) {
		EmployeeServiceImpl employeeService = new EmployeeServiceImpl();
		employeeService.addEmployee(new Employe(1, "kousar", 70000));
		employeeService.addEmployee(new Employe(2, "sneha", 90000));
		employeeService.addEmployee(new Employe(3, "gazi", 30000));
		employeeService.addEmployee(new Employe(4, "nasima", 25000));
		employeeService.addEmployee(new Employe(5, "hyder", 50000));
		System.out.println();

		System.out.println("All employee List");
		System.out.println("=====================");
		for(Employe employe:employeeService.getAllEmployes()) {
			System.out.println(employe);
		}
		System.out.println();
		
		System.out.println("Get Employee by ID: 2");
		Employe emp = employeeService.getEmployeById(2);
		if(emp!=null) {
			System.out.println("Found: "+emp);
		} else {
			System.out.println("Employee Not Found with Id: "+emp);
		}
		System.out.println();
		
		System.out.println("Employee updating with Id 1");
		Employe updated = employeeService.updateEmploye(new Employe(1, "malli", 10000));
		if(updated != null) {
			System.out.println("Updated Employee: "+updated);
		} else {
			System.out.println("Employee Not Found");
		}
		System.out.println();
		
		System.out.println("Delete with employee id is 5");
		employeeService.deleteEmploye(5);
		System.out.println();
		
		System.out.println("After modifications all employees List");
		System.out.println("=======================================");
		for(Employe employe:employeeService.getAllEmployes()) {
			System.out.println(employe);
		}
	}

}
