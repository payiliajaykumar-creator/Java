package com.ajay;

public class Employee {
	   String name ;
	   double salary;
	   
	void displaydetails() {
		
		System.out.println(name +""+salary);
	}
	
	

	public static void main(String[] args) {
		
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		
		e1.name="ajay";
		e1.salary=250000;
		e2.name ="rahul";
		e2.salary=30000;
		
		
		e1.displaydetails();
		e2.displaydetails();
		
		
		

	}

}
