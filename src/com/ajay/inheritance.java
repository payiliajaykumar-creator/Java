package com.ajay;

   class Employee{
	   String name = "ajay";
	   int salary=25000;
	  void    display(){
	    	 
		  System.out.println(name +" "+salary);
	    	 
	     }
	   
	   
   }

   class developer extends Employee{
	void    writecode(){
		   
		System.out.println(name +" "+salary);   
		   
	   }
	   
	   
   }

public class inheritance {

	public static void main(String[] args) {
		
		
		  developer d1 = new developer();
		  d1.writecode();
           d1.display();
	}

}
