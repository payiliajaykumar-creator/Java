package com.ajay;

public class createtwoobjects {
	
	
    String name = "ajay";
    int age =22;
    
    void display() {
    	
    	System.out.println(name+""+age);
    }
    
   class demo{
    String name1="Rahul";
    int age1=22;
    
     void disply() {
		  
		  System.out.println(name1+""+age1);
		  
		  
	  }
		  
    }
	
	public static void main(String[] args) {
		
 
		 createtwoobjects s1= new createtwoobjects();
		 demo s2 = new demo();
		 
		 s1.display();
	   
	    s2.disply();
   
		
		
		 
		
	}

}
