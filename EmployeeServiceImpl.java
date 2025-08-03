package com.codegnan.oopprograms;

import java.util.ArrayList;
import java.util.List;

public class EmployeeServiceImpl implements EmployeeService{
	List<Employe> employeList = new ArrayList<>();
	@Override
	public void addEmployee(Employe employe) {
		employeList.add(employe);
		System.out.println("Employee added: "+employe);
	}

	@Override
	public Employe getEmployeById(int id) {
		for(Employe e:employeList) {
			if(e.getId()==id) {
				return e;
			}
		}
		return null;
	}

	@Override
	public Employe updateEmploye(Employe employe) {
		for(int i=0; i<employeList.size(); i++) {
			if(employeList.get(i).getId()==employe.getId()) {
				employeList.set(i, employe);
//				System.out.println("Employee updated: "+employe);
				return employe;
			}
		}
		System.out.println("Employee with id: "+employe.getId()+" not found");
		return null;
	}

	@Override
	public void deleteEmploye(int id) {
		boolean found = false;
		for(int i=0; i<employeList.size(); i++) {
			if(employeList.get(i).getId()==id) {
				employeList.remove(i);
				found=true;
				System.out.println("Employee with id: "+id+" is deleted");
				break;
			}
		}
		if(!found) {
			System.out.println("Employee with id: "+id+" not found");
		}
	}

	@Override
	public List<Employe> getAllEmployes() {	
		return employeList;
	}

}
