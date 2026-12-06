package com.ajay;
//parametezed constuctor  belongs non static member 
public class constuctor {
   constuctor(int age, String name) {
		System.out.println(age+name);
  }
	public static void main(String[] args) {
	   
		constuctor c1 = new constuctor(22,"sai");
		constuctor c2 = new constuctor(44, "ram");
		
		
		
		
		}

}
