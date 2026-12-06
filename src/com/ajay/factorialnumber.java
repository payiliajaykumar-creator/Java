package com.ajay;

public class factorialnumber {

    static int factorial(int n) {

        int fact = 1;

        for (int i = 1; i <= n; i++) {

            fact = fact * i;

        }

        return fact;
    }

    public static void main(String[] args) {

        int result = factorial(66);

        System.out.println("Factorial is " + result);
    }
}