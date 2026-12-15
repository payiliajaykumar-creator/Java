package com.ajay;

import java.util.ArrayList;
import java.util.Arrays;

public class Collection12 {

	public static void main(String[] args) {

 
		
		ArrayList<Integer> number = new ArrayList<>();
		
		
	    number.addAll(Arrays.asList(10, 20, 30, 40, 50));
		
		
		System.out.println(number);
		
		for(int i = 0;i<number.size();i++) {
		
		
		System.out.println(number.get(i));
		
		}
		
	}

}
