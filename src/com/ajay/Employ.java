package com.ajay;


  class Employee{
	  
	 
	  void displayname(){
		  
		  System.out.println("hello" );
		  
	  }
	  
	  
  }

  class developer extends  Employee {
	  
	  
	  void writecode() {
		  
		   
		  System.out.println("hello writer");
	  }
  }



  public class Employ {
	
	public static void main(String[] args) {
		
		developer d1  = new developer();
		
		d1.displayname();
		d1.writecode();
		

	}

}
