package com.ajay;

import java.util.ArrayList;
import java.util.Iterator;

public class CollectionIterator10 {

	public static void main(String[] args) {

		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("ajay");
		names.add("jay mahashmati");
	    names.add("mahalali");
	    

		  Iterator<String> itr = names.iterator();

	        while (itr.hasNext()) {
	            System.out.println(itr.next());
	        }
	    }
		

	}


