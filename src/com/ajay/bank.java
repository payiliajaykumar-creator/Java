package com.ajay;

public class bank {
	
	int balance = 1000;
	
	public void  withdrawamount(int amount )throwsthrows InsufficientBalanceException  {
		
		if (amount > balance) {
			
			
		    throw new InsufficientBalanceException("Insufficient balance!");

				
				
			}
		
		else {
			
			
			balance = balance - amount;
		
		
		
		}
	
	
		}
	
	

	public static void main(String[] args) {


		
   try {
	   
	   
	   withdrawamount(1200);
	   
   }

   
   catch (Exceptipon E) {
	   System.out.println(E.getMessage());
   }
	}

}
