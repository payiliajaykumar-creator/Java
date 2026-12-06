package com.ajay;

public class insfficentbalanceException extends Exception {

    public bank1(String message) {
        super(message);
    }

}


 class Bank1 {

    int balance = 500;

    void withdraw(int amount) throws InsufficientBalanceException {

        if (amount > balance) {

            throw new InsufficientBalanceException("Insufficient balance!");

        } else {

            balance = balance - amount;

            System.out.println("Remaining balance: " + balance);

        }
    }
}