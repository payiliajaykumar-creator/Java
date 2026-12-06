package com.ajay;

public class Exception123 {

	public static void main(String[] args) {
		
		
		int age = 16;
		try {
			
			if (age>=18) {
				
				System.out.println("vote is elible ");
			}
			
			
			else {
				
				System.out.println("not elible ");
			 }
			
		}	
			catch(Exception E) {
				
				
				System.out.println("eooer");
				
			}
			
			
			finally {
				
				
				System.out.println("age verification complted ");
			}
			

	}
}
