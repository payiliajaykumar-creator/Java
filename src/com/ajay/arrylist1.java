package com.ajay;
import java.util.ArrayList;
public class arrylist1 {

	public static void main(String[] args) {
		
		
		ArrayList<String> names = new ArrayList<>();
		
		names.add("python");
		names.add("java");
		names.add("springboot");
		System.out.println(names);
		
		names.remove("python");
		System.out.println(names);
	}

}
