package com.codegnan.oopprograms;

public class MultipleInterfaceExample {

	public static void main(String[] args) {
		Mercedes m = new Mercedes();
//		Vehicle v = m;
		m.listenMusic();
		m.watchMovie();
		m.turn();
		m.run();
		m.stop();
		System.out.println();
		
		Vehicle v=m;
		v.turn();
		v.run();
		v.stop();
		System.out.println();
		
		Entertainment e = m;
		e.watchMovie();
		e.listenMusic();
		System.out.println();

	}

}
