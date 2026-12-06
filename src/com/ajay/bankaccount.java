package com.ajay;

public class bankaccount {

	
	
	String acountholder ;
	double balance ;
	
	void display() {
		
		System.out.println(acountholder+""+balance );
	}
	
	
	public static void main(String[] args) {

  bankaccount b1 =new bankaccount();
  bankaccount b2 =new bankaccount();
  b1.balance=500;
  b1.display();
  b2.display();
  
  
  
		
		

	}

}
