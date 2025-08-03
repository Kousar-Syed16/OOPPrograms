package com.codegnan.oopprograms;

public class MovieTicketDemo {

	public static void main(String[] args) {
//		MovieTicket m1 = new MovieTicket();
//		m1.bookSeats(4);
//		m1.cancelSeats(2);
//		m1.displayBookingInfo();
//		System.out.println();
		
		MovieTicket m2 = new MovieTicket();
		m2.setMovieName("Superman");
		m2.setTotalSeats(100);
		m2.bookSeats(10);
		m2.cancelSeats(1);
		System.out.println(m2.getAvailableSeats());
		System.out.println(m2.isSoldOut());
		m2.resetBooking();
		m2.displayBookingInfo();
	}

}
