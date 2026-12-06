package com.ajay;

public class car {
  
	   String name;
	   int price;
	   
	   
	   car(String a ,int b){
		  name=a;
		  price=b;
		     
	   }
	
    
	  void disply() {
		  
		  System.out.println(name+" "+price);
		  
		  
	  }
	public static void main(String[] args) {
		
         car c1 = new car("bmw",50000);	
		car c2= new car ("Audi",40000);
		
		c1.disply();
		c2.disply();
		
	}

}
