package com.ajay;

public class exception12345 {
	
	static void checkage(int age )throws Exception{
		
		if (age<18) {
			
			throw  new Exception("not eligible for voating");
		}
	
	
	else {
		
		
		System.out.println("not eligible");
	}
	
	
	

	public static void main(String[] args) {

 
		try {
			
			
			checkage(22);
			
		}
		
		
		catch(Exception E) {
			
			System.out.println(E.getMessage());
		}

	}

}
