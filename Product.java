package com.codegnan.oopprograms;

public class Product {
	
	int productid;
	String productName;
	double price;
	int quantity;
	
	public Product(int productid, String productName, double price, int quantity) {
		this.productid = productid;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
	}
	
	public Product(int productid, String productName) {
		this.productid = productid;
		this.productName = productName;
		this.price = 0.0;
		this.quantity = 1;
	}
	
	public void updateQuantity(int quantity) {
		this.quantity = quantity;
		System.out.println("Product Quantity: "+this.quantity);
	}
	
	public void updateQuantity(int quantity, boolean add) {
		if(add) {
			this.quantity += quantity;
			System.out.println("Updated quantity: "+this.quantity);
		} else {
			this.quantity = quantity;
			System.out.println("Replaced Quantity: "+this.quantity);
		}
	}
	
	public void addStock(int qty) {
		if(qty>0) {
			this.quantity += qty;
			System.out.println("Adding "+qty+" quantity units to the stock.");
		} else {
			System.out.println("Invalid adding.");
		}
	}
	
	public void removeStock(int qty) {
		if(qty>0 && qty <= this.quantity) {
			this.quantity -= qty;
			System.out.println("Removing "+qty+" quantity units from the stock.");
		} else {
			System.out.println("Insuffient quantity units/ Invalid units.");
		}
	}
	
	public double discount() {
		if(quantity >= 6) {
			return 15.0;
		} else {
			if(quantity >= 3 && quantity < 6) {
				return 10.0;
			} else {
				return 5.0;
			}
		}
	}
	
	public double getTotalCost() {
		return price * quantity;
	}
	
	public double getDiscountAmount() {
		return getTotalCost() * discount() / 100.0;
	}
	
	public double getFinalPrice() {
		return getTotalCost() - getDiscountAmount();
	}
	
	public void printProductDetials() {
		System.out.println("=======PRODUCT DETAILS=======");
		System.out.println("Product id: "+productid);
		System.out.println("Product name: "+productName);
		System.out.println("Product price: "+price);
		System.out.println("Product quantity: "+quantity);
		System.out.println("Discount %: "+discount());
		System.out.println("Discount amount: "+getDiscountAmount());
		System.out.println("Final payable amount: "+getFinalPrice());	
	}
}
