package com.ajay;




class employe {
	
 int  id = 32;
 String name = "ajayt";
 double salary  = 25000;
     
 
     public static void main(String[]args) {
    	 
    	 
    	employe obj =  new employe();
    	
    	
    	 System.out.println(obj);
    	 
     }


	 @Override
	 public String toString() {
		return "employe [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	 }
    	 
     }