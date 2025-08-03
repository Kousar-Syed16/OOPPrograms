package com.codegnan.oopprograms;

public class MovieTicket {
	private String movieName;
	private int totalSeats;
	private int seatsBooked;
	public String getMovieName() {
		return movieName;
	}
	public void setMovieName(String movieName) {
		this.movieName = movieName;
	}
	public int getTotalSeats() {
		return totalSeats;
	}
	public void setTotalSeats(int totalSeats) {
		this.totalSeats = totalSeats;
	}
	public int getSeatsBooked() {
		return seatsBooked;
	}
	public void setSeatsBooked(int seatsBooked) {
		this.seatsBooked = seatsBooked;
	}
	public MovieTicket() {
		this.movieName = "Avatar";
		this.totalSeats = 50;
		this.seatsBooked = 0;
	}
	public void bookSeats(int number) {
		if(number>seatsBooked) {
			this.seatsBooked += number;
			System.out.println("Successfully booked "+number+" seats.");
		} else {
			System.out.println("Invalid number");
		}
	}
	public void cancelSeats(int number) {
		if(number<=seatsBooked) {
			this.seatsBooked -= number;
			System.out.println("Successfully cancelled "+number+" seats");
		}else {
			System.out.println("Invalid number");
		}
	}
	public void displayBookingInfo() {
		System.out.println("Display booking info: ");
		System.out.println("Movie: "+this.movieName);
		System.out.println("Total Seats: "+this.totalSeats);
		System.out.println("Seats Booked: "+this.seatsBooked);
		int availableSeats = totalSeats - seatsBooked;
		System.out.println("Available Seats: "+availableSeats);
	}
	public int getAvailableSeats() {
		return totalSeats - seatsBooked;
	}
	public boolean isSoldOut() {
		if(seatsBooked == totalSeats) {
			return true;
		}else {
			return false;
		}
	}
	public void resetBooking() {
		if(seatsBooked == 0) {
			System.out.println("Show is cancelled.");
		}else {
			System.out.println("Continue booking..");
		}
	}
}
