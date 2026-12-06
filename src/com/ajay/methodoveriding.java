package com.ajay;


public class methodoveriding{
	
	
	class animal{
	void sound() {
		System.out.println("animal is make sounds ");
		
	}
	}
	
	
	
	class dog extends animal {
	void sound() {
		
		System.out.println("dog is barking");
		
		
	}
	
	}
	public static void main(String[] args) {
		
		
		dog d1 = new dog();
		d1.sound();
		
		
	}

}
