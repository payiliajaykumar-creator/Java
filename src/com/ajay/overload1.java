package com.ajay;



public class overload1 {
	
	void add (int a, int b ) {
		  
		
		System.out.println(a+b);
	}
	

	void add ( int a , int  b, int c ) {
		 
		
		System.out.println(a+b+c); 
		
	}
	
	
	
	public static void main(String[] args) {
		
		overload1 v1 = new overload1();
		
		v1.add(12,34);
		v1.add(12, 120, 320);
		
		
		
		
		
		

	}

}
 