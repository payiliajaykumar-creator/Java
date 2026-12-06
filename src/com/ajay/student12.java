package com.ajay;

public class student12 {
	String brand;
	int price;
	
	
	student12(){
		brand="vivo";
		price =200000;
		
	}
	
	
	void display() {
		System.out.println(brand+" "+price);
	}
	


	public static void main(String[] args) {
		
       student12 s1 =  new student12();
		
		s1.display();
		
		
	}

}
