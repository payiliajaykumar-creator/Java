package com.ajay;

public class employee1 {
	
	String name ;
	int salary ;
	
	employee1(String a , int b){
		
		this.name=a;
		this.salary=b;
	}
	
	
	void display() {
		
		
		System.out.println(name +" "+ salary);
		;
	}
	

	public static void main(String[] args) {
		
		  
		employee1 s1 = new employee1("ajay",25000);
		employee1 s2= new employee1("Rahul", 30000);
		
		
s1.display();
s2.display();
	}

}
