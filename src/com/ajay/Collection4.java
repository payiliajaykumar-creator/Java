package com.ajay;

import java.util.ArrayList;

public class Collection4 {

	public static void main(String[] args) {


		
		ArrayList<Integer> names  = new ArrayList<>();
		
		
		names.add(1);
		names.add(2);
		names.add(3);
		names.add(4);
		
		System.out.println(names);
		
	
		
		names.addFirst(0);
		
		System.out.println(names);
		
		names.removeLast();
		
		System.out.println(names);
		
		
		
		
	}

}
