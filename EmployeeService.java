package com.codegnan.oopprograms;

import java.util.List;

public interface EmployeeService {
	public void addEmployee(Employe employe);

	public Employe getEmployeById(int id);

	public Employe updateEmploye(Employe employe);

	public void deleteEmploye(int id);

	public List<Employe> getAllEmployes();
}
