package com.codegnan.oopprograms;

public class AppointmentTest {

	public static void main(String[] args) {
		Appointment genericAppointment = new Appointment();
		genericAppointment.schedule();
		DoctorAppointment doctorAppointment = new DoctorAppointment();
		doctorAppointment.schedule();
		DentistAppointment dentistAppointment = new DentistAppointment();
		dentistAppointment.schedule();

	}

}
