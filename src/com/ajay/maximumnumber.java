package com.ajay;

public class maximumnumber {
	
	static int findmax(int a,int b) {
		
		
		if (a>b) {
			
			return a;
		}
		 else {
			 
			return b ; 
			 
		 }
		
	}
	
	

	public static void main(String[] args) {
		
		
		int result=findmax(25,40);
		
		System.out.println("maximum number is "+ result);
		
		
	}

}
