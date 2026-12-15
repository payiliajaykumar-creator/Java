package com.ajay;

import java.util.LinkedList;
import java.util.Queue;

public class Collection6 {

//que doent acept duplicates 
//last in last out 
	 Queue<Integer> q = new LinkedList<>();

     q.offer(10);
     q.offer(20);
     q.offer(30);

     System.out.println(q);

     System.out.println(q.poll());

     System.out.println(q.peek());

     System.out.println(q.size());
	
	
	
	
	
	
	
	
	
	
}
