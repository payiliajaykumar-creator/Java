package com.ajay;

public class exception12 {

	public static void main(String[] args) {

    int marks= 85;
    
    
    
    
    try {
    	
    	
    	   if (marks<=35) {
    		   
    		   System.out.println("student passed ");
    		   
    		   
    	   }
    	
    	
    	   else {
    		   
    		   System.out.println("student not passed ");
    	   }
    	
    }
		
		catch( Exception E) {
			
			System.out.println("student with eoor ");
		}
		
		
		finally {
			System.out.println("program terminted sussfully");
			
			
		}
		
		
		
	}

}
