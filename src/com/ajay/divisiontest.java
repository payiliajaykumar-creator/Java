package com.ajay;


public class divisiontest {

	public static void main(String[] args) {
	
		int a = 20;
		int b = 0;
		

		 try {
			 
			 int result= a/b;
			 System.out.println(result);
			 
		 }
		
		
		 catch(ArithmeticException e) {
			 
			 
			 System.out.println("not deivied by value ");
		 }
		 
		 finally {
			 
			 System.out.println("calucation completed ");
		 }
	}

}
