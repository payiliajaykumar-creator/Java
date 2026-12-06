package com.ajay;

public class mobile {
	
	String brand ;
	double price;
	
	void display() {
		System.out.println(brand+""+price);
	}
	

	public static void main(String[] args) {
		
		mobile m1 = new mobile();
		mobile m2 = new mobile();
		
		m1.brand="samsung";
		m1.price = 30000;
		
		m2.brand = "vivo";
		 m2.price=1800;
	
		m1.display();
		m2.display();
		 
	}

}
