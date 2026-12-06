package com.ajay;

public class exception1234 {

	public static void main(String[] args) {

int marks = 20;
		try {
		if (marks<0 || marks>100) {
			
			
			throw new  IllegalArgumentException("invalid marks ");
				
			
		}
		
		else if (marks<30) {
			
			throw new ArithmeticException("student failed ");
		}
		

		else {
			
			System.out.println("student passed");
		}

		
		}
		catch(IllegalArgumentException E) {
			
			
			System.out.println(E.getMessage());
			
		}
		
		catch (ArithmeticException E) {
			
			System.out.println(E.getMessage());
			
			
		}
		
	
		finally {
			
			System.out.println("resuly cheling completed ");
		}
	}

}
