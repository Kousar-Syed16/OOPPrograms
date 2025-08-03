package com.codegnan.oopprograms;

import java.util.Scanner;

public class DoctorAppointment extends Appointment{
	void schedule() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Specialization: ");
		String specialization = scanner.next();
		System.out.println("Doctor appointment scheduled for "+specialization);
	}
}
