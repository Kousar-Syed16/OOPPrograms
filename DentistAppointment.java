package com.codegnan.oopprograms;

import java.util.Scanner;

public class DentistAppointment extends Appointment {
	void schedule() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Dental procedure: ");
		String procedure = scanner.next();
		System.out.println("Dentist appointment scheduled for "+procedure);
	}
}
