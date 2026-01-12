package com.design.pattern.structural.proxy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String pin;
        int amount;

        System.out.print("Enter your pin: ");
        pin = scanner.nextLine();
        BankAccount account = new BankAccountProxy(pin);

        System.out.print("Enter amount to withdraw: ");
        amount = scanner.nextInt();
        account.withdraw(amount);
    }
}
