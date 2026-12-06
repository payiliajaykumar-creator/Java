package com.ajay;

import java.util.HashMap;

public class hash {

	public static void main(String[] args) {
		
		
		
		HashMap <Integer,String> num = new  HashMap<>();
		
		
		
		num.add("Ajay");
		num.add("Rahul");
		num.add("kiran");
		
		 System.out.println(num);
		 System.out.println(num.get(2));
		 System.out.println(num.contains("kiran"));

	}

}
