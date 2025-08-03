package com.codegnan.oopprograms;

public class ProductDemo {

	public static void main(String[] args) {
		
		Product p1 = new Product(201, "NoteBook", 40.0, 5);
		p1.addStock(3);
		p1.removeStock(2);
		System.out.println("Total cost: "+p1.getTotalCost());
		p1.printProductDetials();
		System.out.println();
		
		Product p2 = new Product(202, "Pens");
		p2.updateQuantity(3);
		p2.updateQuantity(4, true);
		p2.addStock(2);
		p2.removeStock(4);
		p2.printProductDetials();
		
	}

}
