package com.ajay;

import java.util.LinkedList;

public class Collections2 {

	public static void main(String[] args) {


		LinkedList<Integer> name = new LinkedList<>();
		
		
		name.add(1);
		name.add(2);
		name.add(3);
		name.add(3);
	
		System.out.println(name);
		
		
		name.addFirst(0);
		
		name.addLast(20);
		name.removeLast();
		
		
		System.out.println(name);
		
	
	}

}
