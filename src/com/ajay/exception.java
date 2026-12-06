package com.ajay;

public class exception {

	     
	public static void main(String[] args) {
		
		 int balance = 5000;
	     int amount = 7000;

		
		
		
    if  (amount >balance ) {
    	
    	System.out.println("insufficent balance ");
    }
        
  
    else {
    	
    	balance= balance-amount;
    	
    	
    	System.out.println(balance);
    }
		
	}

}
