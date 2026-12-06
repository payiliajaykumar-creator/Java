package com.ajay;





class bank {
	
	void interst(){
		System.out.println("bank interst rate is 5%");
	}
	
	
}



class sbi extends bank {
	
	
	void interst() {
		
		System.out.println("sbi interst rate is 7 %");
	}
	
	
	
}


public class inheritance1 {

	public static void main(String[] args) {
		
		sbi s1 = new sbi();
		s1.interst();
		

	}

}
