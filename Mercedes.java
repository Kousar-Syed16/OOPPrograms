package com.codegnan.oopprograms;

public class Mercedes implements Vehicle, Entertainment {

	@Override
	public void watchMovie() {
		System.out.println("Mercedes watching movie");
		
	}

	@Override
	public void listenMusic() {
		System.out.println("Mercedes listen music");
		
	}

	@Override
	public void turn() {
		System.out.println("Mercedes turning");
	}

	@Override
	public void run() {
		System.out.println("Mercedes running");
		
	}

	@Override
	public void stop() {
		System.out.println("Mercedes stop");
		
	}

}
