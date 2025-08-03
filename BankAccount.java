package com.codegnan.oopprograms;

public class BankAccount {

	double balance;
	public BankAccount(double balance) {
		this.balance = balance;
	}
	public void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited in Cash: "+balance);
	}
	
	public void deposit(double amount, int chequeNumber) {
		balance += amount;
		System.out.println("Deposited "+amount+" via Cheque #" +chequeNumber);
	}
	
	public void deposit(double amount, int transactionId, String bankName) {
		balance += amount;
		System.out.println("Deposited : "+amount+" via Online");
		System.out.println("TransactionId: "+transactionId+" Bank: "+bankName);
	}
	
	public void showBalance() {
		System.out.println("Current Balance: "+balance);
	}
}
