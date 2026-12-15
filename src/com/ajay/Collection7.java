package com.ajay;

import java.util.HashSet;

public class Collection7 {

	//hash doent allow duplication  because its set 
	//ist doent not allow insertion oder 
	//doent acept null values 

	public static void main(String[] args) {


		HashSet<Integer> Nam = new HashSet<>();
		
		
		Nam.add(2);
		
		Nam.add(3);
		Nam.add(4);
		 
		
		Nam.add(5);
		
		System.out.println(Nam);
		

	}

}
