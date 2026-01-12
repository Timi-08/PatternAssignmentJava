package com.design.pattern.structural.proxy;

public class RealBankAccount implements BankAccount {
    private double balance = 5000;

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful. Balance: " + balance);
        } else {
            System.out.println("Insufficient funds");
        }
    }
}
