package com.ajay;

public class sumofnumbers {
	
	
	static int calculatesum(int n ) {
		
		int sum = 0;
		for(int i=1;i<=n;i++) {
			
		sum = sum+ i;
			
			
		}
		
		return sum;
	}

	public static void main(String[] args) {
		
		int result = calculatesum(5);
		
		System.out.println(result);

	}

}
