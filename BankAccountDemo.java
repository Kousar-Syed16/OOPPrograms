package com.codegnan.oopprograms;

public class BankAccountDemo {

	public static void main(String[] args) {
		
		BankAccount ba = new BankAccount(5000);
		ba.deposit(2000);
		ba.showBalance();
		ba.deposit(1000, 987654321);
		ba.showBalance();
		ba.deposit(500, 123456789, "StateBank");
		ba.showBalance();
		
	}

}
