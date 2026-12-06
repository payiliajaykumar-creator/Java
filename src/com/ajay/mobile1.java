package com.ajay;

public class mobile1 {
	
	        String brand;
	        int price ;
	        
	        
	        mobile1(){
	        	
	        	this("vivo",20000);
	        	
	        }
	
	
	mobile1(String a,int b) {
		
		this.brand=a;
		this.price=b;
		
		
		
		
		
	}
	
	void display() {
		
		
		
		System.out.println(brand+" "+ price);
	}
	
	
	

	public static void main(String[] args) {
	
		
		mobile1 e1 = new mobile1();
		
		e1.display();
		

	}

}
