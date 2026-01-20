package BankingSystem;

import java.util.Stack;

public class Account {
    private int accountID;
    private int customerID;
    private String type;
    private double balance;
    private Stack<Transaction> transactionStack = new Stack<>();

    public Account(int accountID, int customerID, String type, double balance) {
        this.accountID = accountID;
        this.customerID = customerID;
        this.type = type;
        this.balance = balance;
    }

    public int getAccountID() {
        return accountID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Stack<Transaction> getTransactionStack() {
        return transactionStack;
    }

    @Override
    public String toString() {
        return "Account ID: " + accountID + ", Balance: " + balance;
    }
}

