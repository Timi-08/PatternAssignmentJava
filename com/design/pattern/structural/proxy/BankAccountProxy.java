package com.design.pattern.structural.proxy;

public class BankAccountProxy implements BankAccount {
    private RealBankAccount realAccount;
    private final String pin;

    public BankAccountProxy(String pin) {
        this.pin = pin;
    }

    public void withdraw(double amount) {
        if (pin.equals("1234")) {
            if (realAccount == null) {
                realAccount = new RealBankAccount(); // lazy loading
            }
            realAccount.withdraw(amount);
        } else {
            System.out.println("Invalid PIN. Access denied.");
        }
    }
}
