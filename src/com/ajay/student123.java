package com.ajay;

public class student123 {
	
	   String name;
	   int age;
	   
	student123(){
		
		name = "ajay";
		age=23;
		
	}
	
	student123(String a ,int b ){
		name = a;
		age=b;
		
	}
	void display() {
		
		System.out.println(name+" "+ age);
	}
	
	public static void main (String[]args) {
		
		
		student123 s1 = new student123();
		student123  s2 = new student123("ajay",21);
		
		s1.display();
		s2.display();
		
	}
	
}