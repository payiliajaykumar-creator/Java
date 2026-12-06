package com.ajay;

public class productdetails {
	
	 String productname;
	 double price ;
	int  quantity ;
	
	 void disply() {
		 
		System.out.println(productname+""+price+""+quantity);
		 
	 }
	
	public static void main(String[] args) {
		
		productdetails p1= new productdetails();
		productdetails p2 = new productdetails();
		
		p1.productname ="laptop";
		p1.price=55000;
		p1.quantity=2;
		p2.productname = "mobile ";
		p2.price= 20000;
		p2.quantity=3;
		
		p1.disply();
		p2.disply();
	}

}
