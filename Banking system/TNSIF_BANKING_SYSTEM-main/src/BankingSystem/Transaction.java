package BankingSystem;


import java.time.LocalDateTime;

public class Transaction {
    private static int counter = 1;

    private int transactionID;
    private int accountID;
    private String type;
    private double amount;
    private LocalDateTime timestamp;

    public Transaction(int accountID, String type, double amount) {
        this.transactionID = counter++;
        this.accountID = accountID;
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "TxnID: " + transactionID +
                ", Type: " + type +
                ", Amount: " + amount +
                ", Time: " + timestamp;
    }
}

