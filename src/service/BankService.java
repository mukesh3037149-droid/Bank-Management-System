package service;

import model.BankAccount;

public class BankService {
    private BankAccount account;

    public void createAccount(int accNo, String name, double balance) {
        account = new BankAccount(accNo, name, balance);
        System.out.println(" Account created successfully!");
    }

    public void deposit(double amount) {
        account.deposit(amount);
        System.out.println(" Amount deposited successfully!");
    }

    public void withdraw(double amount) {
        if (account.withdraw(amount)) {
            System.out.println(" Withdrawal successful!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void checkBalance() {
        System.out.println(" Current Balance: " + account.getBalance());
    }

    public boolean hasAccount() {
        return account != null;
    }
}
