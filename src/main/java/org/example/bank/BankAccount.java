package org.example.bank;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private int accountNumber;
    private String accountHolder;
    private double balance;
    private List<Transaction> transactions = new ArrayList<>();

    public BankAccount(int accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = 0.0;
    }

    public void deposit(double amount) {
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, LocalDateTime.now()));
    }

    public String withdraw(double amount) {
        if (amount > balance) return "Insufficient funds.";
        balance -= amount;
        transactions.add(new Transaction("WITHDRAW", amount, LocalDateTime.now()));
        return "Withdrawal successful.";
    }

    // Getters
    public int getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }
}
