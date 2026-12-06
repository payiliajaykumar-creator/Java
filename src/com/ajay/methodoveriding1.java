package com.ajay;



     class animal123 {
    	 
    	 void sound(){
    		 
    		 System.out.println("anaimal is big animnal");
    		 
    	 }
    	 
    	 
    	 
     }

     
     class dog extends animal123 {
    	
    	 void sound () {
    		 System.out.println("dog barking");
    		 
    	 }
    	 
    	 
    	 
     }


public class methodoveriding1 {

	public static void main(String[] args) {
		

		
		dog d1 = new dog();
		d1.sound();
		
		
		
	}

}

