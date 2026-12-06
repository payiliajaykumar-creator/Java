package com.ajay;

import java.util.HashSet;

public class hashset {

	public static void main(String[]args) {
	
		
		HashSet<Integer> number = new HashSet<>();
		
          number.add(10);
          number.add(20);
          number.add(30);
          number.add(10);
          number.add(40);
          
          System.out.println(number.contains(20));
	}


}