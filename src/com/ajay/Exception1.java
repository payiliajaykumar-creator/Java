package com.ajay;

public class Exception1 {

	public static void main(String[] args) {

   int number  = 15;
   
	try {
		
		
		
		if (number%2==0) {
			
			System.out.println("even number ");
		}
	}
		
		catch(Exception e) {
			
			System.out.println("exception error  ");
			
		}
		
		finally {
			
			
			System.out.println("program completed susfully");
		}
		

	}

}
