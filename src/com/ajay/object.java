package com.ajay;

public class object {
	
	 String name ;
	 int age;
	   
	void display() {
		
		System.out.println(name +""+age);
	}
	

	public static void main(String[] args) {
		
		object s1 = new object();
		
		object s2 = new object();

		s1.name ="ajay";
		s1.age =32;
		s2.name="rahul";
		s2.age=32;
		
		
		s1.display();
		s2.display();
		
	}

}
