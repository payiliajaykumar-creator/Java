package com.ajay;



public class checkagereturn {
	
	
	 static String checkage(int age) {
		 
		 if(age>=18) {
			 
			 return " eligible";
			 
			 
		 }
		
		 else {
			 
			 
			 return "not eligible";
		 }
		 
		 
	 }

	public static void main(String[] args) {
		
		String vote =checkage(21);
		
		System.out.println(vote);
		
		
	}

}
