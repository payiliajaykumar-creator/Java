package com.ajay;

public class evenorodd {

	static String checkevenodd(int a ) {
		
		if(a % 2 == 0) {
			
			return "even";
			
		} 
		
		
		else {
			return "odd";
			
			
			
		}
		
	}
	
	
	public static void main(String[] args) {
	
		
		String result = checkevenodd(15);
		
		System.out.println(result);

	}

}
