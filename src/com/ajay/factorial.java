package com.ajay;

public class factorial {

	static int factorial(int n) {

		int fact = 1;
		for (int j = 1; j <= n; j++) {

			fact= fact * j;

		}
		
		
		return fact;
	}

	public static void main(String[] args) {

		int result = factorial(5);
		System.out.println(result);

	}

}
