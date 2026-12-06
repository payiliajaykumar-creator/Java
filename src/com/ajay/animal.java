package com.ajay;

   public class animal{
	
	void  eat(){
		  
		 System.out.println("animal is eating"); 
		  
		  
		  
	  }
   }
	
	class dog extends animal {
		
		void bark() {
			
			
			
			System.out.println("dog is barking ");
		}
		
		
		
		
	
	
	

	public static void main(String[] args) {
		
		
		dog d1 = new dog();
		
		d1.bark();
		d1.eat();

		
		
	}

}
