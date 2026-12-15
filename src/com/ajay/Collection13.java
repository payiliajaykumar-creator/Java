package com.ajay;

import java.util.ArrayList;
import java.util.Arrays;

public class Collection13 {

	public static void main(String[] args) {


		ArrayList<Integer> number = new ArrayList<>();
		
		number.addAll(Arrays.asList(10, 20, 30, 40, 50));
		
		
		for(int i =0; i<number.size();i++) {
			
			
			if(number.get(i) % 2 != 0) {
				System.out.println(number.get(i));
				
				
			}
		}

		
	}

}
