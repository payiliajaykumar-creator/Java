package com.ajay;

import java.util.ArrayList;

public class Collection8 {

	public static void main(String[] args) {
		
		ArrayList<String> names = new ArrayList<>();
		
		
		names.add("Ajay");
		names.add("rohith sharma");
		names.add("Virat KOhili ");
		
		
		
		System.out.println(names);
		
		names.remove(2);
		
				
		System.out.println(names );
		
		names.remove("Ajay");

		System.out.println(names);
		
		names.add(1, "dj");
        System.out.println(names);		
		
		
		
		
	}

}
