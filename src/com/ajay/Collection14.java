package com.ajay;

import java.util.ArrayList;
import java.util.Iterator;

public class Collection14 {

	public static void main(String[] args) {

      ArrayList<String> names =new  ArrayList<>();
		
	 	
      names.add("sai");
      names.add("gopal");
      names.add("ram");
      
      
      Iterator<String> itr = names.iterator();
      
      while(itr.hasNext()) {
    	  
    	  String name = itr.next();
    	  
    	  if(name.equals("ram")) {
    		  
    		  itr.remove();
    	
    	  
    		  System.out.println(names);
    	  }
    	  
     }
      
   
	}

}
