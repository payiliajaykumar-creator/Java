package com.ajay;

public class bankcheck {

	public static void main(String[] args) {
		
		int balance = 5000;
		int withdraw = 7000;
		
		try {
			
		   if(withdraw<balance) {
			   
			   
			     balance= balance-withdraw;
			     System.out.println("after withdraw balance is "+balance );
			   
		   }
		 
		   
		   
		 catch( Exception E) {
			 System.out.println("insffisnet balance ");
			 
			 
		 }
		   
		 finally {
			 
			 System.out.println("program terminted susffully");
		 }
	

	}

}
}