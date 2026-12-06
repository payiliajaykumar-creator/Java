package com.ajay;



    class bank {
    	
    	
    	void interst() {
    		
    		
    		System.out.println("bank interst is 5 %");
    	}
    	
    	
    }
       
class sbi extends bank {
	   
	 void interst() {
		 
		 System.out.println("bank interst is 7%");
	 }
	
}

  class hdfc extends bank  {
	  
	  
	  void interst () {
	  
	   System.out.println("bank interst is 88%");
	  
	  
  }


public class inheritance12 {
	
	
	public static void main(String []args) {
		
		
		sbi b1 = new sbi();
		b1.interst();
		
		hdfc h1 = new hdfc();
		h1.interst();
	}
	
	
}

}
